package cn.bugstack.domain.strategy.service.rule.chain.impl;


import cn.bugstack.domain.strategy.repository.IStrategyRepository;
import cn.bugstack.domain.strategy.service.rule.chain.AbstractLogicChain;
import cn.bugstack.domain.strategy.service.rule.chain.factory.DefaultChainFactory;
import cn.bugstack.types.common.Constants;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

/**
 * Description: 黑名单责任链节点
 * Author: yuki
 * CreateTime: 2025/9/16 16:34
 */

@Slf4j
@Component("rule_blacklist")
public class BlackListLogicChain extends AbstractLogicChain {

    @Resource
    private IStrategyRepository iStrategyRepository;

    public DefaultChainFactory.StrategyAwardVO logic(Long strategyId, String userId){

        String ruleValue = iStrategyRepository.getStrategyRuleValue(strategyId, this.ruleModel());

        //拆分rule_blacklist的奖品、用户对
        String[] ruleValueStrs = ruleValue.split(Constants.COLON);
        Long awardId = Long.valueOf(ruleValueStrs[0]);

        //将blacklist中用户拆分，检查userId是否存在于blacklist中
        String[] blackList = ruleValueStrs[1].split(Constants.SPLIT);
        for(String blackUserId : blackList){
            if(blackUserId.equals(userId)){
                log.info("黑名单责任链节点接管");
                return DefaultChainFactory.StrategyAwardVO.builder()
                        .awardId(awardId)
                        .ruleModel(ruleModel())
                        .build();
            }
        }

        log.info("黑名单责任链节点放行");
        return this.next().logic(strategyId, userId);

    }

    public String ruleModel(){
        return "rule_blacklist";
    }
}
