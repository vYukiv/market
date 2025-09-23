package cn.bugstack.domain.strategy.service.rule.chain.impl;


import cn.bugstack.domain.strategy.repository.IStrategyRepository;
import cn.bugstack.domain.strategy.service.armory.IStrategyDispatch;
import cn.bugstack.domain.strategy.service.rule.chain.AbstractLogicChain;
import cn.bugstack.domain.strategy.service.rule.chain.factory.DefaultChainFactory;
import cn.bugstack.types.common.Constants;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.*;

/**
 * Description: 权重责任链节点
 * Author: yuki
 * CreateTime: 2025/9/16 16:34
 */

@Slf4j
@Component("rule_weight")
public class WeightLogicChain extends AbstractLogicChain {

    @Resource
    private IStrategyRepository iStrategyRepository;

    private Long userScore = 0L;

    @Resource
    private IStrategyDispatch iStrategyDispatch;

    public DefaultChainFactory.StrategyAwardVO logic(Long strategyId, String userId){

        String ruleValue = iStrategyRepository.getStrategyRuleValue(strategyId, this.ruleModel());

        //将rule_weight拆分为weight_award对
        Map<Long, String> weightAward = getWeightAwardMap(ruleValue);
        //如果没有rule_weight规则（ruleValue为空） 直接放行
        if(weightAward == null || weightAward.isEmpty()){
            return this.next().logic(strategyId, userId);
        }

        //将key从小到大排好序
        List<Long> weightSet = new ArrayList<>(weightAward.keySet());
        Collections.sort(weightSet);

        //找到第一个比userScore小的key
        Long nextValue = weightSet.stream()
                .filter(key -> userScore >= key)
                .reduce((first, last) -> last)
                .orElse(null);

        if(nextValue != null){

            log.info("权重责任链节点接管");
            Long awardId = iStrategyDispatch.getLotteryResult(strategyId, nextValue.intValue());
            return DefaultChainFactory.StrategyAwardVO.builder()
                    .awardId(awardId)
                    .ruleModel(ruleModel())
                    .build();
        }

        log.info("权重责任链节点放行");
        return this.next().logic(strategyId, userId);
    }

    public String ruleModel(){
        return "rule_weight";
    }

    public Map<Long, String> getWeightAwardMap (String ruleValue){

        Map<Long, String> resultMap = new HashMap<Long, String>();
        String[] pairs = ruleValue.split(Constants.SPACE);
        for(String pair : pairs){
            if(pair == null || pair.isEmpty()){
                return resultMap;
            }
            String[] weightAward = pair.split(Constants.COLON);
            if(weightAward.length != 2){
                throw new IllegalArgumentException("rule_value invalid input format" + pair);
            }
            resultMap.put(Long.valueOf(weightAward[0]), weightAward[1]);

        }

        return resultMap;
    }

}
