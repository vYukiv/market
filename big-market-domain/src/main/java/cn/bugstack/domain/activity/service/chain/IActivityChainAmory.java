package cn.bugstack.domain.activity.service.chain;


/**
 * Description: 活动责任链装配接口
 * Author: yuki
 * CreateTime: 2025/10/4 17:42
 */

public interface IActivityChainAmory {

    IActivityChain next();

    IActivityChain appendNext(IActivityChain nextChainNode);
}
