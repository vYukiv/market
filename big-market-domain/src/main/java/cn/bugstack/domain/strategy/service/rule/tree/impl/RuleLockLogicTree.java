package cn.bugstack.domain.strategy.service.rule.tree.impl;


import cn.bugstack.domain.strategy.model.vo.AfterFilterScenarioVO;
import cn.bugstack.domain.strategy.service.rule.chain.factory.DefaultChainFactory;
import cn.bugstack.domain.strategy.service.rule.tree.ILogicTree;
import cn.bugstack.domain.strategy.service.rule.tree.factory.DefaultTreeFactory;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * Description: 决策树上锁规则节点
 * Author: yuki
 * CreateTime: 2025/9/17 20:55
 */

@Component("rule_lock")
@Slf4j
public class RuleLockLogicTree implements ILogicTree {

    private Long userRaffleCount = 10L;

    public DefaultTreeFactory.AftercheckVO logic(Long strategyId, String userId, Long awardId, String ruleValue){
        log.info("进入加锁奖品检查节点");
        Long raffleCount = 0L;

        try {
            raffleCount = Long.parseLong(ruleValue);
        } catch (Exception e) {
            throw new RuntimeException("规则过滤-次数锁异常 ruleValue: " + ruleValue + " 配置不正确");
        }

        if(userRaffleCount >= raffleCount){
            return DefaultTreeFactory.AftercheckVO.builder()
                    .afterFilterScenarioVo(AfterFilterScenarioVO.ALLOW)
                    .strategyAwardVO(DefaultTreeFactory.StrategyAwardVO.builder()
                            .awardId(awardId)
                            .build())
                    .build();
        }

        return DefaultTreeFactory.AftercheckVO.builder()
                .afterFilterScenarioVo(AfterFilterScenarioVO.TAKE_OVER)
                .build();
    }

}
