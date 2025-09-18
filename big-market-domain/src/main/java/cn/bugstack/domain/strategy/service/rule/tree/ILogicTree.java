package cn.bugstack.domain.strategy.service.rule.tree;


import cn.bugstack.domain.strategy.service.rule.tree.factory.DefaultTreeFactory;

/**
 * Description: 决策树接口
 * Author: yuki
 * CreateTime: 2025/9/17 20:53
 */

public interface ILogicTree {

    DefaultTreeFactory.ActionAfterTreeNode logic(Long strategyId, String userId, Long awardId);

}
