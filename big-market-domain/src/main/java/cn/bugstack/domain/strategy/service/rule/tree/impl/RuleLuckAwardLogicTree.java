package cn.bugstack.domain.strategy.service.rule.tree.impl;


import cn.bugstack.domain.strategy.model.vo.AfterFilterScenarioVo;
import cn.bugstack.domain.strategy.service.rule.tree.ILogicTree;
import cn.bugstack.domain.strategy.service.rule.tree.factory.DefaultTreeFactory;
import org.springframework.stereotype.Component;

/**
 * Description: 决策书幸运奖品节点
 * Author: yuki
 * CreateTime: 2025/9/17 20:54
 */

@Component("rule_luck_award")
public class RuleLuckAwardLogicTree implements ILogicTree {

    public DefaultTreeFactory.ActionAfterTreeNode logic(Long strategyId, String userId, Long awardId){
        return DefaultTreeFactory.ActionAfterTreeNode.builder()
                .afterFilterScenarioVo(AfterFilterScenarioVo.TAKE_OVER)
                .strategyAwardData(DefaultTreeFactory.StrategyAwardData.builder()
                        .awardId(101L)
                        .awardValue("1,100")
                        .build())
                .build();
    }

}
