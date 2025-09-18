package cn.bugstack.domain.strategy.service.rule.chain.impl;


import cn.bugstack.domain.strategy.service.armory.IStrategyDispatch;
import cn.bugstack.domain.strategy.service.rule.chain.AbstractLogicChain;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

/**
 * Description: 加锁奖品责任链节点
 * Author: yuki
 * CreateTime: 2025/9/16 16:35
 */

@Slf4j
@Component("default")
public class DefaultLogicChain extends AbstractLogicChain {

    @Resource
    IStrategyDispatch iStrategyDispatch;

    public Long logic(Long strategyId, String userId){

        log.info("默认操作责任链节点接管");
        return iStrategyDispatch.getLotteryResult(strategyId);

    }

    public String ruleModel(){
        return "default";
    }

}
