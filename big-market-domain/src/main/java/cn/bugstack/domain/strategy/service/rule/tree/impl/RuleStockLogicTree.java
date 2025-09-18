package cn.bugstack.domain.strategy.service.rule.tree.impl;


import cn.bugstack.domain.strategy.model.vo.AfterFilterScenarioVo;
import cn.bugstack.domain.strategy.service.rule.tree.ILogicTree;
import cn.bugstack.domain.strategy.service.rule.tree.factory.DefaultTreeFactory;
import org.springframework.stereotype.Component;

/**
 * Description: 决策树库存规则节点
 * Author: yuki
 * CreateTime: 2025/9/17 20:57
 */

@Component("rule_stock")
public class RuleStockLogicTree implements ILogicTree {

    public DefaultTreeFactory.ActionAfterTreeNode logic(Long strategyId, String userId, Long awardId){
        return DefaultTreeFactory.ActionAfterTreeNode.builder()
                .afterFilterScenarioVo(AfterFilterScenarioVo.TAKE_OVER)
                .build();
    }

}
