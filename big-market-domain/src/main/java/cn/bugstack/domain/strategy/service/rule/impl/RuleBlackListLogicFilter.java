package cn.bugstack.domain.strategy.service.rule.impl;


import cn.bugstack.domain.strategy.model.entity.ActionAfterFilterEntity;
import cn.bugstack.domain.strategy.model.entity.FilterMatterEntity;
import cn.bugstack.domain.strategy.model.vo.AfterFilterScenarioVo;
import cn.bugstack.domain.strategy.repository.IStrategyRepository;
import cn.bugstack.domain.strategy.service.annotation.LogicStrategy;
import cn.bugstack.domain.strategy.service.rule.ILogicFilter;
import cn.bugstack.domain.strategy.service.rule.factory.DefaultLogicFactory;
import cn.bugstack.types.common.Constants;
import lombok.extern.apachecommons.CommonsLog;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

/**
 * Description: 黑名单抽奖过滤
 * Author: yuki
 * CreateTime: 2025/9/10 20:52
 */

@Slf4j
@Component
@LogicStrategy(logicMode = DefaultLogicFactory.LogicModel.RULE_BLACKLIST)
public class RuleBlackListLogicFilter implements ILogicFilter<ActionAfterFilterEntity.FilterBeforeRaffleEntity> {

    @Resource
    private IStrategyRepository iStrategyRepository;

    @Override
    public ActionAfterFilterEntity<ActionAfterFilterEntity.FilterBeforeRaffleEntity> filter(FilterMatterEntity filterMatterEntity){

        log.info("userId is {}, strategyId is {}, ruleModel is {}",filterMatterEntity.getUserId(), filterMatterEntity.getStrategyId(), filterMatterEntity.getRuleModel());
        String userId = filterMatterEntity.getUserId();

        //检查策略中是否有rule_blacklist
        String ruleValue = iStrategyRepository.getStrategyRuleValue(filterMatterEntity.getStrategyId(), filterMatterEntity.getAwardId(), filterMatterEntity.getRuleModel());

        //拆分rule_blacklist的奖品、用户对
        String[] ruleValueStrs = ruleValue.split(Constants.COLON);
        Long awardId = Long.valueOf(ruleValueStrs[0]);

        //将blacklist中用户拆分，检查userId是否存在于blacklist中
        String[] blackList = ruleValueStrs[1].split(Constants.SPLIT);
        for(String blackUserId : blackList){
            if(blackUserId.equals(userId)){
                return ActionAfterFilterEntity.<ActionAfterFilterEntity.FilterBeforeRaffleEntity>builder()
                        .ruleModel(DefaultLogicFactory.LogicModel.RULE_BLACKLIST.getCode())
                        .data(ActionAfterFilterEntity.FilterBeforeRaffleEntity.builder()
                                .strategyId(filterMatterEntity.getStrategyId())
                                .awardId(awardId)
                                .build())
                        .code(AfterFilterScenarioVo.TAKE_OVER.getCode())
                        .info(AfterFilterScenarioVo.TAKE_OVER.getInfo())
                        .build();

            }
        }

        return  ActionAfterFilterEntity.<ActionAfterFilterEntity.FilterBeforeRaffleEntity>builder()
                .code(AfterFilterScenarioVo.ALLOW.getCode())
                .info(AfterFilterScenarioVo.ALLOW.getInfo())
                .build();

    }

}
