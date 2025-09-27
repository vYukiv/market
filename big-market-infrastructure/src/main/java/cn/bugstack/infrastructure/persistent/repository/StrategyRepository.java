package cn.bugstack.infrastructure.persistent.repository;


import cn.bugstack.domain.strategy.model.entity.StrategyAwardEntity;
import cn.bugstack.domain.strategy.model.entity.StrategyEntity;
import cn.bugstack.domain.strategy.model.entity.StrategyRuleEntity;
import cn.bugstack.domain.strategy.model.vo.*;
import cn.bugstack.domain.strategy.repository.IStrategyRepository;
import cn.bugstack.infrastructure.persistent.dao.*;
import cn.bugstack.infrastructure.persistent.po.*;
import cn.bugstack.infrastructure.persistent.redis.RedissonService;
import cn.bugstack.types.common.Constants;
import lombok.Builder;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Param;
import org.checkerframework.checker.units.qual.Volume;
import org.redisson.api.RBlockingDeque;
import org.redisson.api.RBlockingQueue;
import org.redisson.api.RDelayedQueue;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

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
    private IRuleTreeDao iRuleTreeDao;

    @Resource
    private IRuleTreeNodeDao iRuleTreeNodeDao;

    @Resource
    private IRuleTreeNodeLineDao iRuleTreeNodeLineDao;

    @Resource
    private RedissonService redissonService;

    @Override
    public List<StrategyAwardEntity> queryStrategyAwardList(Long strategyId){

        // 优先从缓存获取
        String cacheKey = Constants.RedisKey.STRATEGY_AWARD_LIST_KEY + strategyId;
        List<StrategyAwardEntity> strategyAwardEntities = redissonService.getValue(cacheKey);
        if (null != strategyAwardEntities && !strategyAwardEntities.isEmpty()) return strategyAwardEntities;
        // 从库中获取数据
        List<StrategyAward> strategyAwards = iStrategyAwardDao.queryStrategyAwardListByStrategyId(strategyId);
        log.info("奖品列表:{}", strategyAwards);
        strategyAwardEntities = new ArrayList<>(strategyAwards.size());
        for (StrategyAward strategyAward : strategyAwards) {
            StrategyAwardEntity strategyAwardEntity = StrategyAwardEntity.builder()
                    .strategyId(strategyAward.getStrategyId())
                    .awardId(strategyAward.getAwardId())
                    .awardTitle(strategyAward.getAwardTitle())
                    .awardSubtitle(strategyAward.getAwardSubtitle())
                    .awardCount(strategyAward.getAwardCount())
                    .awardCountSurplus(strategyAward.getAwardCountSurplus())
                    .awardRate(strategyAward.getAwardRate())
                    .sort(strategyAward.getSort())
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

        String ruleModel = strategy.getRuleModels().substring(0,strategy.getRuleModels().length()-1);
        strategy.setRuleModels(ruleModel);

        //构建strategyEntity
        strategyEntity = StrategyEntity.builder()
                .strategyId(strategy.getStrategyId())
                .strategyDesc(strategy.getStrategyDesc())
                .ruleModel(strategy.getRuleModels())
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
    @Override
    public RuleTreeVO getRuleTreeVOByTreeId(String treeId){

        // 优先从缓存获取
        String cacheKey = Constants.RedisKey.RULE_TREE_VO_KEY + treeId;
        RuleTreeVO ruleTreeVOCache = redissonService.getValue(cacheKey);
        if (null != ruleTreeVOCache) return ruleTreeVOCache;

        // 从数据库获取
        RuleTree ruleTree = iRuleTreeDao.queryRuleTreeByTreeId(treeId);
        List<RuleTreeNode> ruleTreeNodes = iRuleTreeNodeDao.queryRuleTreeNodeListByTreeId(treeId);
        List<RuleTreeNodeLine> ruleTreeNodeLines = iRuleTreeNodeLineDao.queryRuleTreeNodeLineListByTreeId(treeId);

        // 1. tree node line 转换Map结构
        Map<String, List<RuleTreeNodeLineVO>> ruleTreeNodeLineMap = new HashMap<>();
        for (RuleTreeNodeLine ruleTreeNodeLine : ruleTreeNodeLines) {
            RuleTreeNodeLineVO ruleTreeNodeLineVO = RuleTreeNodeLineVO.builder()
                    .treeId(ruleTreeNodeLine.getTreeId())
                    .ruleNodeFrom(ruleTreeNodeLine.getTreeNodeFrom())
                    .ruleNodeTo(ruleTreeNodeLine.getTreeNodeTo())
                    .ruleLimitType(RuleLimitTypeVO.valueOf(ruleTreeNodeLine.getRuleLimitType()))
                    .afterFilterScenarioVo(AfterFilterScenarioVO.valueOf(ruleTreeNodeLine.getRuleLimitValue()))
                    .build();

            List<RuleTreeNodeLineVO> ruleTreeNodeLineVOList = ruleTreeNodeLineMap.computeIfAbsent(ruleTreeNodeLine.getTreeNodeFrom(), k -> new ArrayList<>());
            ruleTreeNodeLineVOList.add(ruleTreeNodeLineVO);
        }

        // 2. tree node 转换为Map结构
        Map<String, RuleTreeNodeVO> treeNodeMap = new HashMap<>();
        for (RuleTreeNode ruleTreeNode : ruleTreeNodes) {
            RuleTreeNodeVO ruleTreeNodeVO = RuleTreeNodeVO.builder()
                    .treeId(ruleTreeNode.getTreeId())
                    .ruleKey(ruleTreeNode.getRuleKey())
                    .ruleDesc(ruleTreeNode.getRuleDesc())
                    .ruleValue(ruleTreeNode.getRuleValue())
                    .treeNodeLineVOList(ruleTreeNodeLineMap.get(ruleTreeNode.getRuleKey()))
                    .build();
            treeNodeMap.put(ruleTreeNode.getRuleKey(), ruleTreeNodeVO);
        }

        // 3. 构建 Rule Tree
        RuleTreeVO ruleTreeVODB = RuleTreeVO.builder()
                .treeId(ruleTree.getTreeId())
                .treeName(ruleTree.getTreeName())
                .treeDesc(ruleTree.getTreeDesc())
                .treeRootNode(ruleTree.getTreeRootNodeKey())
                .treeNodeMap(treeNodeMap)
                .build();

        redissonService.setValue(cacheKey, ruleTreeVODB);
        return ruleTreeVODB;
    }

    public void cacheStrategyAwardStock(List<StrategyAwardEntity> strategyAwardEntities){

        for(StrategyAwardEntity strategyAward : strategyAwardEntities){
            String cacheKey = Constants.RedisKey.STRATEGY_AWARD_STOCK_KEY + strategyAward.getStrategyId() + Constants.UNDERLINE + strategyAward.getAwardId();
            if (redissonService.isExists(cacheKey)) return;
            redissonService.setAtomicLong(cacheKey, strategyAward.getAwardCount());
        }
    }


    public boolean substractAwardStock(String cacheKey) {

        long surplus = redissonService.decr(cacheKey);

        if (surplus < 0) {
            redissonService.setValue(cacheKey, 0);
            return false;
        }

        String surplusLockKey = cacheKey + surplus;
        boolean lock = redissonService.setNx(surplusLockKey);

        if (!lock) {
            log.info("策略奖品加锁失败{}", surplus);
        }

        return lock;
    }

    public void sendStrategyAwardConsumeQueue(StrategyAwardVO strategyAwardVO){

        String cacheKey = Constants.RedisKey.STATEGY_AWARD_STOCK_QUEUE_KEY;

        RBlockingQueue<StrategyAwardVO> blockingDeque = redissonService.getBlockingQueue(cacheKey);
        RDelayedQueue<StrategyAwardVO> delayedQueue = redissonService.getDelayedQueue(blockingDeque);

        delayedQueue.offer(strategyAwardVO, 3, TimeUnit.SECONDS);
    }

    public StrategyAwardVO takeStrategyAwardQueueValue(){

        String cacheKey = Constants.RedisKey.STATEGY_AWARD_STOCK_QUEUE_KEY;
        RBlockingQueue<StrategyAwardVO> blockingQueue = redissonService.getBlockingQueue(cacheKey);
        return blockingQueue.poll();

    }

    public void updateAwardStock(Long strategyId, Long awardId){
        StrategyAward strategyAward = new StrategyAward();
        strategyAward.setStrategyId(strategyId);
        strategyAward.setAwardId(awardId);
        iStrategyAwardDao.updateStrategyAwardStock(strategyAward);
    }

    public StrategyAwardEntity queryStrategyAwardEntity(Long strategyId, Long awardId){

        String cacheKey = Constants.RedisKey.STRATEGY_AWARD_KEY + strategyId + Constants.UNDERLINE + awardId;
        StrategyAwardEntity strategyAwardEntity = redissonService.getValue(cacheKey);
        if (null != strategyAwardEntity) return strategyAwardEntity;
        // 查询数据
        StrategyAward strategyAwardReq = new StrategyAward();
        strategyAwardReq.setStrategyId(strategyId);
        strategyAwardReq.setAwardId(awardId);
        StrategyAward strategyAwardRes = iStrategyAwardDao.queryStrategyAward(strategyAwardReq);
        // 转换数据
        strategyAwardEntity = StrategyAwardEntity.builder()
                .strategyId(strategyAwardRes.getStrategyId())
                .awardId(strategyAwardRes.getAwardId())
                .awardTitle(strategyAwardRes.getAwardTitle())
                .awardSubtitle(strategyAwardRes.getAwardSubtitle())
                .awardCount(strategyAwardRes.getAwardCount())
                .awardCountSurplus(strategyAwardRes.getAwardCountSurplus())
                .awardRate(strategyAwardRes.getAwardRate())
                .sort(strategyAwardRes.getSort())
                .build();
        // 缓存结果
        redissonService.setValue(cacheKey, strategyAwardEntity);
        // 返回数据
        return strategyAwardEntity;
    }




}
