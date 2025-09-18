package cn.bugstack.domain.strategy.service.rule.tree.factory.engine;


import cn.bugstack.domain.strategy.service.rule.tree.factory.DefaultTreeFactory;

/**
 * Description: 决策树引擎接口
 * Author: yuki
 * CreateTime: 2025/9/17 21:00
 */

public interface ILogicTreeEngine {

    DefaultTreeFactory.StrategyAwardData process(Long strategyId, String userId, Long awardId);
}
