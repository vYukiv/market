package cn.bugstack.domain.strategy.service.rule.tree.impl;


import cn.bugstack.domain.strategy.model.vo.AfterFilterScenarioVO;
import cn.bugstack.domain.strategy.model.vo.StrategyAwardVO;
import cn.bugstack.domain.strategy.repository.IStrategyRepository;
import cn.bugstack.domain.strategy.service.armory.IStrategyDispatch;
import cn.bugstack.domain.strategy.service.rule.tree.ILogicTree;
import cn.bugstack.domain.strategy.service.rule.tree.factory.DefaultTreeFactory;
import cn.bugstack.types.common.Constants;
import lombok.extern.slf4j.Slf4j;
import org.checkerframework.checker.units.qual.A;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

/**
 * Description: 决策树库存规则节点
 * Author: yuki
 * CreateTime: 2025/9/17 20:57
 */

@Component("rule_stock")
@Slf4j
public class RuleStockLogicTree implements ILogicTree {

    @Resource
    IStrategyDispatch iStrategyDispatch;

    @Resource
    IStrategyRepository iStrategyRepository;

    public DefaultTreeFactory.AftercheckVO logic(Long strategyId, String userId, Long awardId, String ruleValue){
        log.info("进入库存检查节点");

        String cacheKey = Constants.RedisKey.STRATEGY_AWARD_STOCK_KEY + strategyId + Constants.UNDERLINE + awardId;
        boolean enough = iStrategyDispatch.substractAwardStock(cacheKey);

        if(enough){

            iStrategyRepository.sendStrategyAwardConsumeQueue(StrategyAwardVO.builder()
                            .strategyId(strategyId)
                            .awardId(awardId)
                            .build());

            return DefaultTreeFactory.AftercheckVO.builder()
                    .afterFilterScenarioVo(AfterFilterScenarioVO.ALLOW)
                    .strategyAwardVO(DefaultTreeFactory.StrategyAwardVO.builder()
                            .awardId(awardId)
                            .awardValue(ruleValue)
                            .build())
                    .build();

        }


        return DefaultTreeFactory.AftercheckVO.builder()
                .afterFilterScenarioVo(AfterFilterScenarioVO.TAKE_OVER)
                .build();
    }

}
