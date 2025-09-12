package cn.bugstack.domain.strategy.service.rule.impl;


import cn.bugstack.domain.strategy.model.entity.ActionAfterFilterEntity;
import cn.bugstack.domain.strategy.model.entity.FilterMatterEntity;
import cn.bugstack.domain.strategy.model.vo.AfterFilterScenarioVo;
import cn.bugstack.domain.strategy.repository.IStrategyRepository;
import cn.bugstack.domain.strategy.service.annotation.LogicStrategy;
import cn.bugstack.domain.strategy.service.rule.ILogicFilter;
import cn.bugstack.domain.strategy.service.rule.factory.DefaultLogicFactory;
import cn.bugstack.types.common.Constants;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.*;

/**
 * Description: 权重抽奖过滤
 * Author: yuki
 * CreateTime: 2025/9/10 20:51
 */
@Slf4j
@Component
@LogicStrategy(logicMode = DefaultLogicFactory.LogicModel.RULE_WIGHT)
public class RuleWeightLogicFilter implements ILogicFilter<ActionAfterFilterEntity.FilterBeforeRaffleEntity> {


    @Resource
    private IStrategyRepository iStrategyRepository;

    private Long userScore;


    @Override
    public ActionAfterFilterEntity<ActionAfterFilterEntity.FilterBeforeRaffleEntity> filter(FilterMatterEntity filterMatterEntity){

        //获取策略规则值
        log.info("userId is {}, strategyId is {}, ruleModel is {}",filterMatterEntity.getUserId(), filterMatterEntity.getStrategyId(), filterMatterEntity.getRuleModel());
        String ruleValue = iStrategyRepository.getStrategyRuleValue(filterMatterEntity.getStrategyId(), filterMatterEntity.getAwardId(), filterMatterEntity.getRuleModel());

        //将rule_weight拆分为weight_award对
        Map<Long, String> weightAward = getWeightAwardMap(ruleValue);
        //如果没有rule_weight规则（ruleValue为空） 直接放行
        if(weightAward == null || weightAward.isEmpty()){
            return ActionAfterFilterEntity.<ActionAfterFilterEntity.FilterBeforeRaffleEntity>builder()
                    .code(AfterFilterScenarioVo.ALLOW.getCode())
                    .info(AfterFilterScenarioVo.ALLOW.getInfo())
                    .build();
        }

        //将key从小到大排好序
        List<Long> weightSet = new ArrayList<>(weightAward.keySet());
        Collections.sort(weightSet);

        log.info("weight set is {}", weightSet);

        //找到第一个比userScore小的key
        Long nextValue = weightSet.stream()
                .filter(key -> userScore >= key)
                .reduce((first, last) -> last)
                .orElse(null);

        log.info("user score is {}", userScore);

        log.info("weight value is {}", nextValue);

        //如果找到了第一个比userScore小的key 接管
        if(nextValue != null){
            return ActionAfterFilterEntity.<ActionAfterFilterEntity.FilterBeforeRaffleEntity>builder()
                    .code(AfterFilterScenarioVo.TAKE_OVER.getCode())
                    .info(AfterFilterScenarioVo.ALLOW.getInfo())
                    .ruleModel(DefaultLogicFactory.LogicModel.RULE_WIGHT.getCode())
                    .data(ActionAfterFilterEntity.FilterBeforeRaffleEntity.builder()
                            .strategyId(filterMatterEntity.getStrategyId())
                            .ruleWeightValueKey(String.valueOf(nextValue))
                            .build())
                    .build();
        }

        //找不到第一个比userScore小的key 放行
        return ActionAfterFilterEntity.<ActionAfterFilterEntity.FilterBeforeRaffleEntity>builder()
                .code(AfterFilterScenarioVo.ALLOW.getCode())
                .info(AfterFilterScenarioVo.ALLOW.getInfo())
                .build();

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
