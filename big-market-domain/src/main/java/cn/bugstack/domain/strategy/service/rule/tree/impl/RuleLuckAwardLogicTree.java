package cn.bugstack.domain.strategy.service.rule.tree.impl;


import cn.bugstack.domain.strategy.model.vo.AfterFilterScenarioVO;
import cn.bugstack.domain.strategy.service.rule.tree.ILogicTree;
import cn.bugstack.domain.strategy.service.rule.tree.factory.DefaultTreeFactory;
import cn.bugstack.types.common.Constants;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

/**
 * Description: 决策书幸运奖品节点
 * Author: yuki
 * CreateTime: 2025/9/17 20:54
 */

@Component("rule_luck_award")
@Slf4j
public class RuleLuckAwardLogicTree implements ILogicTree {

    public DefaultTreeFactory.AftercheckVO logic(Long strategyId, String userId, Long awardId, String ruleValue){
        log.info("进入幸运奖励检查节点");

        String[] split = ruleValue.split(Constants.COLON);
        if (split.length == 0) {
            log.error("规则过滤-兜底奖品，兜底奖品未配置告警 userId:{} strategyId:{} awardId:{}", userId, strategyId, awardId);
            throw new RuntimeException("兜底奖品未配置 " + ruleValue);
        }
        // 兜底奖励配置
        Long luckAwardId = Long.parseLong(split[0]);
        String awardRuleValue = split.length > 1 ? split[1] : "";
        // 返回兜底奖品
        log.info("规则过滤-兜底奖品 userId:{} strategyId:{} awardId:{} awardRuleValue:{}", userId, strategyId, luckAwardId, awardRuleValue);

        return DefaultTreeFactory.AftercheckVO.builder()
                .afterFilterScenarioVo(AfterFilterScenarioVO.TAKE_OVER)
                .strategyAwardVO(DefaultTreeFactory.StrategyAwardVO.builder()
                        .awardId(luckAwardId)
                        .awardValue(awardRuleValue)
                        .build())
                .build();
    }

}
