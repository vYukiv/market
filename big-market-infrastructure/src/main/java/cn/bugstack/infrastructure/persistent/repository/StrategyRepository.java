package cn.bugstack.infrastructure.persistent.repository;


import cn.bugstack.domain.strategy.model.entity.StrategyAwardEntity;
import cn.bugstack.domain.strategy.model.entity.StrategyEntity;
import cn.bugstack.domain.strategy.model.entity.StrategyRuleEntity;
import cn.bugstack.domain.strategy.model.vo.StrategyAwardRuleModelVO;
import cn.bugstack.domain.strategy.repository.IStrategyRepository;
import cn.bugstack.infrastructure.persistent.dao.IStrategyAwardDao;
import cn.bugstack.infrastructure.persistent.dao.IStrategyDao;
import cn.bugstack.infrastructure.persistent.dao.IStrategyRuleDao;
import cn.bugstack.infrastructure.persistent.po.Strategy;
import cn.bugstack.infrastructure.persistent.po.StrategyAward;
import cn.bugstack.infrastructure.persistent.po.StrategyRule;
import cn.bugstack.infrastructure.persistent.redis.RedissonService;
import cn.bugstack.types.common.Constants;
import lombok.Builder;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Description: 策略仓储层实现
 * Author: yuki
 * CreateTime: 2025/9/5 15:51
 */
@Slf4j
@Repository
public class StrategyRepository implements IStrategyRepository {

    @Resource
    private IStrategyAwardDao iStrategyAwardDao;

    @Resource
    private IStrategyDao iStrategyDao;

    @Resource
    private IStrategyRuleDao iStrategyRuleDao;

    @Resource
    private RedissonService redissonService;

    @Override
    public List<StrategyAwardEntity> queryStrategyAwardList(Long strategyId){

        String cacheKey = Constants.RedisKey.STRATEGY_AWARD_KEY + strategyId;
        List<StrategyAwardEntity> strategyAwardEntities = redissonService.getValue(cacheKey);
        if(strategyAwardEntities != null && !strategyAwardEntities.isEmpty()) return strategyAwardEntities;
        List<StrategyAward> strategyAwards = iStrategyAwardDao.queryStrategyAwardListByStrategyId(strategyId);
        strategyAwardEntities = new ArrayList<>(strategyAwards.size());
        for(StrategyAward strategyAward : strategyAwards){
            StrategyAwardEntity strategyAwardEntity = StrategyAwardEntity.builder()
                        .strategyId(strategyAward.getStrategyId())
                        .awardId(strategyAward.getAwardId())
                        .awardRate(strategyAward.getAwardRate())
                        .awardCount(strategyAward.getAwardCount())
                        .awardCountSurplus(strategyAward.getAwardCountSurplus())
                        .build();
            strategyAwardEntities.add(strategyAwardEntity);
        }
        redissonService.setValue(cacheKey, strategyAwardEntities);
        return strategyAwardEntities;
    }

    @Override
    public void storeStrategyAwardRateTableToRedis(String strategyId, BigDecimal rateRange, Map<Integer, Long> shuffledStrategyAwardRateTable){
        redissonService.setValue(Constants.RedisKey.STRATEGY_RATE_RANGE_KEY+strategyId, rateRange.intValue());
        Map<Integer, Long> cacaheRatetable = redissonService.getMap(Constants.RedisKey.STRATEGY_RATE_TABLE_KEY+strategyId);
        cacaheRatetable.putAll(shuffledStrategyAwardRateTable);
    }

    @Override
    public Integer getRateRange(Long strategyId){
        return redissonService.getValue(Constants.RedisKey.STRATEGY_RATE_RANGE_KEY + strategyId);
    }


    @Override
    public Long getLotteryResultAwardId(String strategyId, Integer random){
        return  redissonService.getFromMap(Constants.RedisKey.STRATEGY_RATE_TABLE_KEY + strategyId, random, Integer.class, Long.class);
    }

    @Override
    public StrategyEntity getStrategyEntityByStrategyId(Long strategyId){

        //创建redis key
        String cacheKey = Constants.RedisKey.STRATEGY_KEY + strategyId;

        //尝试从redis中获取
        StrategyEntity strategyEntity = redissonService.getValue(Constants.RedisKey.STRATEGY_KEY + strategyId);

        if(strategyEntity != null) return strategyEntity;

        //从数据库汇中查询strategy
        Strategy strategy = iStrategyDao.queryStrategyByStrategyId(strategyId);

        log.info("strategy is {}", strategy);

        String ruleModel = strategy.getRuleModel().substring(0,strategy.getRuleModel().length()-1);
        strategy.setRuleModel(ruleModel);

        //构建strategyEntity
        strategyEntity = StrategyEntity.builder()
                .strategyId(strategy.getStrategyId())
                .strategyDesc(strategy.getStrategyDesc())
                .ruleModel(strategy.getRuleModel())
                .build();
        //将strategyEntity存回redis
        redissonService.setValue(cacheKey, strategyEntity);
        return strategyEntity;
    }

    @Override
    public StrategyRuleEntity getStrategyRuleEntityByStrategyIdAndRuleModel(Long strategyId, String ruleModel){
        StrategyRule strategyRule = iStrategyRuleDao.queryStrategyRuleByStrategyIdAndRuleModel(strategyId, ruleModel);
        return  StrategyRuleEntity.builder()
                .strategyId(strategyRule.getStrategyId())
                .awardId(strategyRule.getAwardId())
                .ruleType(strategyRule.getRuleType())
                .ruleValue(strategyRule.getRuleValue())
                .ruleDesc(strategyRule.getRuleDesc())
                .ruleModel(strategyRule.getRuleModel())
                .build();
    }

    @Override
    public String getStrategyRuleValue(Long strategyId, Long awardId, String ruleModel){
        StrategyRule strategyRule = new StrategyRule();
        strategyRule.setStrategyId(strategyId);
        strategyRule.setAwardId(awardId);
        strategyRule.setRuleModel(ruleModel);
        return iStrategyRuleDao.queryStrategyRuleValue(strategyRule);
    }

    @Override
    public String getStrategyRuleValue(Long strategyId, String ruleModel){
        StrategyRule strategyRule = new StrategyRule();
        strategyRule.setStrategyId(strategyId);
        strategyRule.setRuleModel(ruleModel);
        return iStrategyRuleDao.queryStrategyRuleValue(strategyRule);
    }

    @Override
    public StrategyAwardRuleModelVO getStrategyAwardRuleModelVOByStrategyIdAndAwardId(Long strategyId, Long awardId){
        String ruleModels = iStrategyAwardDao.queryStrategyAwardRuleModelVOByStrategyIdAndAwardId(StrategyAward.builder()
                        .strategyId(strategyId)
                        .awardId(awardId)
                        .build());

        return StrategyAwardRuleModelVO.builder()
                .ruleModels(ruleModels)
                .build();
    }


}
