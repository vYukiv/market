package cn.bugstack.domain.strategy.service.rule.impl;


import cn.bugstack.domain.strategy.model.entity.ActionAfterFilterEntity;
import cn.bugstack.domain.strategy.model.entity.FilterMatterEntity;
import cn.bugstack.domain.strategy.model.entity.RaffleFactorEntity;
import cn.bugstack.domain.strategy.model.entity.StrategyRuleEntity;
import cn.bugstack.domain.strategy.model.vo.AfterFilterScenarioVo;
import cn.bugstack.domain.strategy.repository.IStrategyRepository;
import cn.bugstack.domain.strategy.service.annotation.LogicStrategy;
import cn.bugstack.domain.strategy.service.rule.ILogicFilter;
import cn.bugstack.domain.strategy.service.rule.factory.DefaultLogicFactory;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.checkerframework.checker.units.qual.A;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import javax.swing.*;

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
                    .code(AfterFilterScenarioVo.ALLOW.getCode())
                    .info(AfterFilterScenarioVo.ALLOW.getInfo())
                    .build();
        }

        Integer requiredRaffleCount = Integer.valueOf(ruleValue);

        if(raffleCount >= requiredRaffleCount){
            return ActionAfterFilterEntity.<ActionAfterFilterEntity.FilterInRaffleEntity>builder()
                    .code(AfterFilterScenarioVo.ALLOW.getCode())
                    .info(AfterFilterScenarioVo.ALLOW.getInfo())
                    .build();
        }

        return ActionAfterFilterEntity.<ActionAfterFilterEntity.FilterInRaffleEntity>builder()
                .code(AfterFilterScenarioVo.TAKE_OVER.getCode())
                .info(AfterFilterScenarioVo.TAKE_OVER.getInfo())
                .build();

    }
}
