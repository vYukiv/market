package cn.bugstack.domain.strategy.service.raffle;


import cn.bugstack.domain.strategy.model.entity.ActionAfterFilterEntity;
import cn.bugstack.domain.strategy.model.entity.RaffleAwardEntity;
import cn.bugstack.domain.strategy.model.entity.RaffleFactorEntity;
import cn.bugstack.domain.strategy.model.entity.StrategyEntity;
import cn.bugstack.domain.strategy.model.vo.AfterFilterScenarioVo;
import cn.bugstack.domain.strategy.model.vo.StrategyAwardRuleModelVO;
import cn.bugstack.domain.strategy.repository.IStrategyRepository;
import cn.bugstack.domain.strategy.service.armory.IStrategyDispatch;
import cn.bugstack.domain.strategy.service.rule.factory.DefaultLogicFactory;
import cn.bugstack.types.enums.ResponseCode;
import cn.bugstack.types.exception.AppException;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.checkerframework.checker.units.qual.A;
import org.springframework.transaction.interceptor.RuleBasedTransactionAttribute;

import javax.annotation.Resource;
import javax.swing.*;

/**
 * Description: 抽奖策略抽象类
 * Author: yuki
 * CreateTime: 2025/9/10 20:53
 */

@Slf4j
public abstract class AbstractRaffleStrategy implements IRaffleStrategy {

    private IStrategyRepository iStrategyRepository;

    private IStrategyDispatch iStrategyDispatch;


    public AbstractRaffleStrategy(IStrategyRepository iStrategyRepository, IStrategyDispatch iStrategyDispatch){
        this.iStrategyRepository = iStrategyRepository;
        this.iStrategyDispatch = iStrategyDispatch;
    }


    @Override
    public RaffleAwardEntity performRaffle(RaffleFactorEntity raffleFactorEntity){

        String userId = raffleFactorEntity.getUserId();
        Long strategyId = raffleFactorEntity.getStrategyId();

        //参数校验
        if(strategyId == null || StringUtils.isBlank(userId)) {
            throw new AppException(ResponseCode.ILLEGAL_PARAMETER.getCode(), ResponseCode.ILLEGAL_PARAMETER.getInfo());
        }

        //查询策略详情
        StrategyEntity strategyEntity = iStrategyRepository.getStrategyEntityByStrategyId(strategyId);

        //执行抽奖前进行过滤操作
        ActionAfterFilterEntity<ActionAfterFilterEntity.FilterBeforeRaffleEntity> actionAfterFilterEntity = null;
        actionAfterFilterEntity = this.checkRaffleBeforeFilter(RaffleFactorEntity.builder().strategyId(strategyEntity.getStrategyId()).userId(userId).build(), strategyEntity.getRuleModels());

        //检查过滤后抽奖是否被接管
        if(actionAfterFilterEntity.getCode().equals(AfterFilterScenarioVo.TAKE_OVER.getCode())){
            //如果被接管 且接管类型为黑名单接管 直接ruturn接管后action的awardId
            if(actionAfterFilterEntity.getRuleModel().equals(DefaultLogicFactory.LogicModel.RULE_BLACKLIST.getCode())){
                return RaffleAwardEntity.builder()
                        .awardId(actionAfterFilterEntity.getData().getAwardId())
                        .build();
            }
            //如果被接管 且接管类型为权重接管 执行带权重的抽奖操作
            else if(actionAfterFilterEntity.getRuleModel().equals(DefaultLogicFactory.LogicModel.RULE_WIGHT.getCode())){

                String ruleWeightValuekey = actionAfterFilterEntity.getData().getRuleWeightValueKey();
                log.info("weightValue is {}", ruleWeightValuekey);
                Long awardId = iStrategyDispatch.getLotteryResult(strategyId, Integer.valueOf(ruleWeightValuekey));

                return RaffleAwardEntity.builder()
                        .awardId(awardId)
                        .build();
            }
        }

        //如果通过过滤器（被放行）则执行默认的抽奖操作
        Long awardId = iStrategyDispatch.getLotteryResult(strategyId);

        raffleFactorEntity.setAwardId(awardId);

        StrategyAwardRuleModelVO strategyAwardRuleModelVO = iStrategyRepository.getStrategyAwardRuleModelVOByStrategyIdAndAwardId(strategyId, awardId);

        if(strategyAwardRuleModelVO.getRuleModels() != null) {

            ActionAfterFilterEntity<ActionAfterFilterEntity.FilterInRaffleEntity> actionAfterFilterEntityIn = null;
            actionAfterFilterEntityIn = checkRaffleInFilter(raffleFactorEntity, strategyAwardRuleModelVO.getInRaffleRuleModel());

            if (AfterFilterScenarioVo.TAKE_OVER.getCode().equals(actionAfterFilterEntityIn.getCode())) {
                log.info("【临时日志】中奖中规则拦截，通过抽奖后规则 rule_luck_award 走兜底奖励。");
                return RaffleAwardEntity.builder()
                        .awardDesc("中奖中规则拦截，通过抽奖后规则 rule_luck_award 走兜底奖励。")
                        .build();
            }
        }

        return RaffleAwardEntity.builder()
                .awardId(awardId)
                .build();




    }

    protected abstract ActionAfterFilterEntity<ActionAfterFilterEntity.FilterBeforeRaffleEntity> checkRaffleBeforeFilter(RaffleFactorEntity build, String ...logics);

    protected abstract ActionAfterFilterEntity<ActionAfterFilterEntity.FilterInRaffleEntity> checkRaffleInFilter(RaffleFactorEntity build, String ...logics);
}
