package cn.bugstack.domain.strategy.service.rule.filter;


import cn.bugstack.domain.strategy.model.entity.ActionAfterFilterEntity;
import cn.bugstack.domain.strategy.model.entity.FilterMatterEntity;
import cn.bugstack.domain.strategy.model.vo.AfterFilterScenarioVO;
import cn.bugstack.domain.strategy.repository.IStrategyRepository;
import cn.bugstack.domain.strategy.service.annotation.LogicStrategy;
import cn.bugstack.domain.strategy.service.rule.filter.factory.DefaultLogicFactory;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

/**
 * Description: 用户抽奖n次后解锁对应奖品
 * Author: yuki
 * CreateTime: 2025/9/12 16:04
 */

@Component
@Slf4j
@LogicStrategy(logicMode = DefaultLogicFactory.LogicModel.RULE_LOCK)
public class RuleLockLogicFilter implements ILogicFilter<ActionAfterFilterEntity.FilterInRaffleEntity> {

    @Resource
    private IStrategyRepository iStrategyRepository;

    public Integer raffleCount;

    public ActionAfterFilterEntity<ActionAfterFilterEntity.FilterInRaffleEntity> filter(FilterMatterEntity filterMatterEntity){

        String ruleValue = iStrategyRepository.getStrategyRuleValue(filterMatterEntity.getStrategyId(), filterMatterEntity.getAwardId(), filterMatterEntity.getRuleModel());

        if(ruleValue == null){
            return ActionAfterFilterEntity.<ActionAfterFilterEntity.FilterInRaffleEntity>builder()
                    .code(AfterFilterScenarioVO.ALLOW.getCode())
                    .info(AfterFilterScenarioVO.ALLOW.getInfo())
                    .build();
        }

        Integer requiredRaffleCount = Integer.valueOf(ruleValue);

        if(raffleCount >= requiredRaffleCount){
            return ActionAfterFilterEntity.<ActionAfterFilterEntity.FilterInRaffleEntity>builder()
                    .code(AfterFilterScenarioVO.ALLOW.getCode())
                    .info(AfterFilterScenarioVO.ALLOW.getInfo())
                    .build();
        }

        return ActionAfterFilterEntity.<ActionAfterFilterEntity.FilterInRaffleEntity>builder()
                .code(AfterFilterScenarioVO.TAKE_OVER.getCode())
                .info(AfterFilterScenarioVO.TAKE_OVER.getInfo())
                .build();

    }
}
