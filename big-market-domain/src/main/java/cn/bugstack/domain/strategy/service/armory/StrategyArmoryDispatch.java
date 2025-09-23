package cn.bugstack.domain.strategy.service.armory;


import cn.bugstack.domain.strategy.model.entity.StrategyAwardEntity;
import cn.bugstack.domain.strategy.model.entity.StrategyEntity;
import cn.bugstack.domain.strategy.model.entity.StrategyRuleEntity;
import cn.bugstack.domain.strategy.repository.IStrategyRepository;
import cn.bugstack.types.common.Constants;
import cn.bugstack.types.enums.ResponseCode;
import cn.bugstack.types.exception.AppException;
import com.google.j2objc.annotations.ObjectiveCName;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.security.SecureRandom;
import java.util.*;

/**
 * Description: 策略军械库实现
 * Author: yuki
 * CreateTime: 2025/9/5 15:41
 */


//接口单一职责原则
@Slf4j
@Service
public class StrategyArmoryDispatch implements IStrategyArmory, IStrategyDispatch{

    @Resource
    private IStrategyRepository iStrategyRepository;


    //查询策略配置
    @Override
    public boolean assembleLotteryStrategy(Long strategyId){

        //获取该策略所有配置奖品
        List<StrategyAwardEntity> strategyAwardEntities = iStrategyRepository.queryStrategyAwardList(strategyId);

        //装配所有奖品
        assembleLotteryStrategy(String.valueOf(strategyId), strategyAwardEntities);

        //获取策略实体
        StrategyEntity strategyEntity = iStrategyRepository.getStrategyEntityByStrategyId(strategyId);

        this.cacheStrategyAwardStock(strategyAwardEntities);

        log.info(strategyEntity.getWeight());
        if(strategyEntity.getWeight() == null) return true;

        String ruleModel = strategyEntity.getWeight();

        //通过strategyId和rule_weight取rule_weight中寻找具体的weight策略
        StrategyRuleEntity strategyRuleEntity = iStrategyRepository.getStrategyRuleEntityByStrategyIdAndRuleModel(strategyId, ruleModel);
        //未找到具体策略抛出异常
        if(strategyRuleEntity == null){
            throw new AppException(ResponseCode.STRATEGY_RULE_WEIGHT_IS_NULL.getCode(), ResponseCode.STRATEGY_RULE_WEIGHT_IS_NULL.getInfo());
        }
        //找到具体策略后将策略转化为HashMap形式
        Map<String, List<Long>> weightAwardsPairs = strategyRuleEntity.getWeigtAwardsMap();

        log.info("map : {}", weightAwardsPairs);

        //将Map中的每个pair装配到redis中
        for(Map.Entry<String, List<Long>> entry : weightAwardsPairs.entrySet()){
            String weight = entry.getKey();
            List<Long> curWeightAwards = entry.getValue();
            List<StrategyAwardEntity> strategyAwardEntitiesClone = new ArrayList<>(strategyAwardEntities);
            strategyAwardEntitiesClone.removeIf(entity -> !curWeightAwards.contains(entity.getAwardId()));
            assembleLotteryStrategy(String.valueOf(strategyId).concat("_").concat(weight), strategyAwardEntitiesClone);
        }

        return true;

    }

    public void assembleLotteryStrategy(String strategyId, List<StrategyAwardEntity> strategyAwardEntities){



        //1.计算最小概率奖品
        BigDecimal minRate = strategyAwardEntities.stream()
                .map(StrategyAwardEntity::getAwardRate)
                .reduce(BigDecimal::min)
                .orElse(BigDecimal.ZERO);

        //2.计算出总概率
        BigDecimal rateSum = strategyAwardEntities.stream()
                .map(StrategyAwardEntity::getAwardRate)
                .reduce(BigDecimal::add)
                .orElse(BigDecimal.ZERO);

        //3.计算出概率数范围
        BigDecimal rateRange =  rateSum.divide(minRate, 0, RoundingMode.CEILING);

        //4.填充索引-奖品id对照表
        List<Long> strategyAwardRateTable = new ArrayList<>(rateRange.intValue());

        for(StrategyAwardEntity strategyAward : strategyAwardEntities){
            Long awardId = strategyAward.getAwardId();
            BigDecimal awardRate = strategyAward.getAwardRate();
            int awardRateNum = awardRate.multiply(rateRange).setScale(0, RoundingMode.CEILING).intValue();
            for(int i = 0; i < awardRateNum; i++){
                strategyAwardRateTable.add(awardId);
            }
        }

        Collections.shuffle(strategyAwardRateTable);

        //5.将索引-奖品id对照表转化为HashMap
        Map<Integer, Long> shuffledStrategyAwardRateTable = new HashMap<Integer, Long>();
        for(int i = 0; i < strategyAwardRateTable.size(); i++){
            shuffledStrategyAwardRateTable.put(i, strategyAwardRateTable.get(i));
        }

        //6.存储到redis
        iStrategyRepository.storeStrategyAwardRateTableToRedis(String.valueOf(strategyId), rateRange, shuffledStrategyAwardRateTable);
    }

    @Override
    public Long getLotteryResult(Long strategyId){
        Integer range = iStrategyRepository.getRateRange(strategyId);
        return iStrategyRepository.getLotteryResultAwardId(String.valueOf(strategyId), new SecureRandom().nextInt(range));
    }

    @Override
    public Long getLotteryResult(Long strategyId, Integer weight){
        String key = String.valueOf(strategyId).concat("_").concat(String.valueOf(weight));
        Integer range = iStrategyRepository.getRateRange(strategyId);
        return iStrategyRepository.getLotteryResultAwardId(key, new SecureRandom().nextInt(range));
    }

    @Override
    public void cacheStrategyAwardStock(List<StrategyAwardEntity> strategyAwardEntities){

        iStrategyRepository.cacheStrategyAwardStock(strategyAwardEntities);

    }

    @Override
    public boolean substractAwardStock(String cacheKey){

        boolean result = iStrategyRepository.substractAwardStock(cacheKey);

        return result;
    }






}
