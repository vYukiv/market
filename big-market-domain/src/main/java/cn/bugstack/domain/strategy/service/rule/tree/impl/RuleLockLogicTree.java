package cn.bugstack.domain.strategy.service.rule.tree.impl;


import cn.bugstack.domain.strategy.model.vo.AfterFilterScenarioVo;
import cn.bugstack.domain.strategy.service.rule.tree.ILogicTree;
import cn.bugstack.domain.strategy.service.rule.tree.factory.DefaultTreeFactory;
import org.springframework.stereotype.Component;

/**
 * Description: 决策树上锁规则节点
 * Author: yuki
 * CreateTime: 2025/9/17 20:55
 */

@Component("rule_lock")
public class RuleLockLogicTree implements ILogicTree {

    public DefaultTreeFactory.ActionAfterTreeNode logic(Long strategyId, String userId, Long awardId){
        return DefaultTreeFactory.ActionAfterTreeNode.builder()
                .afterFilterScenarioVo(AfterFilterScenarioVo.ALLOW)
                .build();
    }

}
