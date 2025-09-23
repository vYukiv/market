package cn.bugstack.domain.strategy.service.rule.chain;


import cn.bugstack.domain.strategy.service.rule.chain.factory.DefaultChainFactory;

/**
 * Description: 责任链接口
 * Author: yuki
 * CreateTime: 2025/9/16 16:33
 */

public interface ILogicChain {

    DefaultChainFactory.StrategyAwardVO logic(Long strategyId, String userId);

    ILogicChain appendNext(ILogicChain iLogicChain);

    ILogicChain next();

}
