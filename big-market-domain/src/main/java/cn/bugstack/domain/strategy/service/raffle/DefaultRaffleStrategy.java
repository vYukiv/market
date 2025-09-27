package cn.bugstack.domain.strategy.service.raffle;


import cn.bugstack.domain.strategy.model.entity.ActionAfterFilterEntity;
import cn.bugstack.domain.strategy.model.entity.FilterMatterEntity;
import cn.bugstack.domain.strategy.model.entity.RaffleFactorEntity;
import cn.bugstack.domain.strategy.model.entity.StrategyAwardEntity;
import cn.bugstack.domain.strategy.model.vo.AfterFilterScenarioVO;
import cn.bugstack.domain.strategy.model.vo.RuleTreeVO;
import cn.bugstack.domain.strategy.model.vo.StrategyAwardRuleModelVO;
import cn.bugstack.domain.strategy.repository.IStrategyRepository;
import cn.bugstack.domain.strategy.service.IRaffleAward;
import cn.bugstack.domain.strategy.service.armory.IStrategyDispatch;
import cn.bugstack.domain.strategy.service.rule.chain.ILogicChain;
import cn.bugstack.domain.strategy.service.rule.filter.ILogicFilter;
import cn.bugstack.domain.strategy.service.rule.chain.factory.DefaultChainFactory;
import cn.bugstack.domain.strategy.service.rule.filter.factory.DefaultLogicFactory;
import cn.bugstack.domain.strategy.service.rule.tree.factory.DefaultTreeFactory;
import cn.bugstack.domain.strategy.service.rule.tree.factory.engine.ILogicTreeEngine;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Description: 默认抽奖策略类
 * Author: yuki
 * CreateTime: 2025/9/10 20:54
 */

@Service
@Slf4j
public class DefaultRaffleStrategy extends AbstractRaffleStrategy implements IRaffleAward {

    @Resource
    private DefaultLogicFactory defaultLogicFactory;

    public DefaultRaffleStrategy(IStrategyRepository iStrategyRepository, IStrategyDispatch iStrategyDispatch, DefaultChainFactory defaultChainFactory, DefaultTreeFactory defaultTreeFactory){
        super(iStrategyRepository, iStrategyDispatch, defaultChainFactory, defaultTreeFactory);
    }


    @Override
    protected ActionAfterFilterEntity<ActionAfterFilterEntity.FilterBeforeRaffleEntity> checkRaffleBeforeFilter(RaffleFactorEntity raffleFactorEntity, String ...logics){

        //过滤器工厂初始化过滤器哈希表 过滤器名称 - 具体过滤器对象
        Map<String, ILogicFilter<ActionAfterFilterEntity.FilterBeforeRaffleEntity>> logicFilterGroup = defaultLogicFactory.openLogicFilter();

        //检查是rule_model中是否有黑名单规则
        String blackList = Arrays.stream(logics)
                .filter(str -> str.contains(DefaultLogicFactory.LogicModel.RULE_BLACKLIST.getCode()))
                .findFirst()
                .orElse(null);

        //如果有黑名单规则：创建FilterMatterEntity，执行过滤操作
        if(StringUtils.isNotBlank(blackList)){
            ILogicFilter<ActionAfterFilterEntity.FilterBeforeRaffleEntity> logicFilter = logicFilterGroup.get(DefaultLogicFactory.LogicModel.RULE_BLACKLIST.getCode());
            FilterMatterEntity filterMatterEntity = new FilterMatterEntity();
            filterMatterEntity.setStrategyId(raffleFactorEntity.getStrategyId());
            filterMatterEntity.setUserId(raffleFactorEntity.getUserId());
            filterMatterEntity.setAwardId(filterMatterEntity.getAwardId());
            filterMatterEntity.setRuleModel(DefaultLogicFactory.LogicModel.RULE_BLACKLIST.getCode());

            //执行过滤操作
            ActionAfterFilterEntity<ActionAfterFilterEntity.FilterBeforeRaffleEntity> actionAfterFilterEntity = logicFilter.filter(filterMatterEntity);

            //如果过滤结果不为放行，直接返回过滤结果
            if(!AfterFilterScenarioVO.ALLOW.getCode().equals(actionAfterFilterEntity.getCode())) {
                return actionAfterFilterEntity;
            }
        }

        //去除掉黑名单规则
        List<String> remainRule = Arrays.stream(logics)
                .filter(s -> !s.equals(DefaultLogicFactory.LogicModel.RULE_BLACKLIST.getCode()))
                .collect(Collectors.toList());

        //预备过滤其他策略规则
        ActionAfterFilterEntity<ActionAfterFilterEntity.FilterBeforeRaffleEntity> actionAfterFilterEntity = null;

        for(String ruleModel : remainRule){
            ILogicFilter<ActionAfterFilterEntity.FilterBeforeRaffleEntity> logicFilter = logicFilterGroup.get(ruleModel);
            FilterMatterEntity filterMatterEntity = new FilterMatterEntity();
            filterMatterEntity.setUserId(raffleFactorEntity.getUserId());
            filterMatterEntity.setStrategyId(raffleFactorEntity.getStrategyId());
            filterMatterEntity.setAwardId(filterMatterEntity.getAwardId());
            filterMatterEntity.setRuleModel(ruleModel);

            actionAfterFilterEntity = logicFilter.filter(filterMatterEntity);

            //如果不放行，则直接返回过滤后得到的action
            if(!actionAfterFilterEntity.getCode().equals(AfterFilterScenarioVO.ALLOW.getCode())) return actionAfterFilterEntity;

        }

        //放行则直接结束函数
        return actionAfterFilterEntity;
    }

    protected ActionAfterFilterEntity<ActionAfterFilterEntity.FilterInRaffleEntity> checkRaffleInFilter(RaffleFactorEntity raffleFactorEntity, String ...logics){

        Map<String, ILogicFilter<ActionAfterFilterEntity.FilterInRaffleEntity>> logicFilterGroup = defaultLogicFactory.openLogicFilter();

        ActionAfterFilterEntity<ActionAfterFilterEntity.FilterInRaffleEntity> actionAfterFilterEntity = null;

        for(String ruleModel : logics){

            ILogicFilter<ActionAfterFilterEntity.FilterInRaffleEntity> logicFilter = logicFilterGroup.get(ruleModel);
            FilterMatterEntity filterMatterEntity = new FilterMatterEntity();
            filterMatterEntity.setUserId(raffleFactorEntity.getUserId());
            filterMatterEntity.setStrategyId(raffleFactorEntity.getStrategyId());
            filterMatterEntity.setAwardId(raffleFactorEntity.getAwardId());
            filterMatterEntity.setRuleModel(ruleModel);

            actionAfterFilterEntity = logicFilter.filter(filterMatterEntity);

            //如果不放行，则直接返回过滤后得到的action
            if(!actionAfterFilterEntity.getCode().equals(AfterFilterScenarioVO.ALLOW.getCode())) return actionAfterFilterEntity;

        }

        //如果没有规则接管，则直接返回actionAfterFilterEntity（ALLOW）放行
        return actionAfterFilterEntity;

    }

    public DefaultChainFactory.StrategyAwardVO chainCheck(Long strategyId, String userId) {

        ILogicChain logicChain = defaultChainFactory.openLogicChain(strategyId);

        DefaultChainFactory.StrategyAwardVO strategyAwardVO = logicChain.logic(strategyId, userId);

        return strategyAwardVO;
    }

    public DefaultTreeFactory.StrategyAwardVO treeCheck(Long strategyId, String userId, Long awardId){

        StrategyAwardRuleModelVO strategyAwardRuleModelVO = iStrategyRepository.getStrategyAwardRuleModelVOByStrategyIdAndAwardId(strategyId, awardId);

        if(strategyAwardRuleModelVO == null){
            return DefaultTreeFactory.StrategyAwardVO.builder()
                    .awardId(awardId)
                    .build();
        }

        String treeId = strategyAwardRuleModelVO.getRuleModels();

        RuleTreeVO treeRoot = iStrategyRepository.getRuleTreeVOByTreeId(treeId);

        if(treeRoot == null){
            throw new RuntimeException("存在抽奖策略配置的规则模型 Key，未在库表 rule_tree、rule_tree_node、rule_tree_line 配置对应的规则树信息 " + strategyAwardRuleModelVO.getRuleModels());
        }

        ILogicTreeEngine iLogicTreeEngine = defaultTreeFactory.openRuleTree(treeRoot);

        DefaultTreeFactory.StrategyAwardVO strategyAwardVO = iLogicTreeEngine.process(strategyId, userId, awardId);

        return strategyAwardVO;
    }

    public List<StrategyAwardEntity> getRaffleAwardList(Long strategyId){

        List<StrategyAwardEntity> strategyAwardEntities = iStrategyRepository.queryStrategyAwardList(strategyId);
        return strategyAwardEntities;
    }




}
