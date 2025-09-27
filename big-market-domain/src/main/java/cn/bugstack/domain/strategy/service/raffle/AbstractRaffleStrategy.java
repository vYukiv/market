package cn.bugstack.domain.strategy.service.raffle;


import cn.bugstack.domain.strategy.model.entity.ActionAfterFilterEntity;
import cn.bugstack.domain.strategy.model.entity.RaffleAwardEntity;
import cn.bugstack.domain.strategy.model.entity.RaffleFactorEntity;
import cn.bugstack.domain.strategy.model.entity.StrategyAwardEntity;
import cn.bugstack.domain.strategy.repository.IStrategyRepository;
import cn.bugstack.domain.strategy.service.IRaffleStrategy;
import cn.bugstack.domain.strategy.service.armory.IStrategyDispatch;
import cn.bugstack.domain.strategy.service.rule.chain.factory.DefaultChainFactory;
import cn.bugstack.domain.strategy.service.rule.tree.factory.DefaultTreeFactory;
import cn.bugstack.types.enums.ResponseCode;
import cn.bugstack.types.exception.AppException;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;

/**
 * Description: 抽奖策略抽象类
 * Author: yuki
 * CreateTime: 2025/9/10 20:53
 */

@Slf4j
public abstract class AbstractRaffleStrategy implements IRaffleStrategy {

    protected IStrategyRepository iStrategyRepository;

    protected IStrategyDispatch iStrategyDispatch;

    protected DefaultChainFactory defaultChainFactory;

    protected DefaultTreeFactory defaultTreeFactory;


    public AbstractRaffleStrategy(IStrategyRepository iStrategyRepository, IStrategyDispatch iStrategyDispatch, DefaultChainFactory defaultChainFactory,DefaultTreeFactory defaultTreeFactory){
        this.iStrategyRepository = iStrategyRepository;
        this.iStrategyDispatch = iStrategyDispatch;
        this.defaultChainFactory = defaultChainFactory;
        this.defaultTreeFactory  = defaultTreeFactory;
    }


    @Override
    public RaffleAwardEntity performRaffle(RaffleFactorEntity raffleFactorEntity){

        String userId = raffleFactorEntity.getUserId();
        Long strategyId = raffleFactorEntity.getStrategyId();

        //参数校验
        if(strategyId == null || StringUtils.isBlank(userId)) {
            throw new AppException(ResponseCode.ILLEGAL_PARAMETER.getCode(), ResponseCode.ILLEGAL_PARAMETER.getInfo());
        }

        log.info("抽奖前责任链检查");
        //抽奖前责任链检查
        DefaultChainFactory.StrategyAwardVO strategyAwardAfterChain = this.chainCheck(strategyId, userId);

        if(!strategyAwardAfterChain.getRuleModel().equals(DefaultChainFactory.RuleModel.RULE_DEFAULT.getCode())){
            return  buildRaffleAwardEntity(strategyId, strategyAwardAfterChain.getAwardId(), null);
        }

        log.info("已得到抽奖结果，进入决策树检查");
        //拿到抽奖结果后进入决策树检查
        Long awardId = strategyAwardAfterChain.getAwardId();
        DefaultTreeFactory.StrategyAwardVO strategyAwardAfterTree = this.treeCheck(strategyId, userId, awardId);

        awardId = strategyAwardAfterTree.getAwardId();

        return buildRaffleAwardEntity(strategyId, awardId, strategyAwardAfterTree.getAwardValue());

//        ILogicChain iLogicChain = defaultChainFactory.openLogicChain(strategyId);
//
//        Long awardId = iLogicChain.logic(strategyId, userId);

//    //查询策略详情
//    StrategyEntity strategyEntity = iStrategyRepository.getStrategyEntityByStrategyId(strategyId);
//
//    //执行抽奖前进行过滤操作
//    ActionAfterFilterEntity<ActionAfterFilterEntity.FilterBeforeRaffleEntity> actionAfterFilterEntity = null;
//    actionAfterFilterEntity = this.checkRaffleBeforeFilter(RaffleFactorEntity.builder().strategyId(strategyEntity.getStrategyId()).userId(userId).build(), strategyEntity.getRuleModels());
//
//    //检查过滤后抽奖是否被接管
//    if(actionAfterFilterEntity.getCode().equals(AfterFilterScenarioVo.TAKE_OVER.getCode())){
//        //如果被接管 且接管类型为黑名单接管 直接ruturn接管后action的awardId
//        if(actionAfterFilterEntity.getRuleModel().equals(DefaultLogicFactory.LogicModel.RULE_BLACKLIST.getCode())){
//            return RaffleAwardEntity.builder()
//                    .awardId(actionAfterFilterEntity.getData().getAwardId())
//                    .build();
//        }
//        //如果被接管 且接管类型为权重接管 执行带权重的抽奖操作
//        else if(actionAfterFilterEntity.getRuleModel().equals(DefaultLogicFactory.LogicModel.RULE_WIGHT.getCode())){
//
//            String ruleWeightValuekey = actionAfterFilterEntity.getData().getRuleWeightValueKey();
//            log.info("weightValue is {}", ruleWeightValuekey);
//            Long awardId = iStrategyDispatch.getLotteryResult(strategyId, Integer.valueOf(ruleWeightValuekey));
//
//            return RaffleAwardEntity.builder()
//                    .awardId(awardId)
//                    .build();
//        }
//    }
//
//        //如果通过过滤器（被放行）则执行默认的抽奖操作
//        Long awardId = iStrategyDispatch.getLotteryResult(strategyId);
//
//        raffleFactorEntity.setAwardId(awardId);
//
//        StrategyAwardRuleModelVO strategyAwardRuleModelVO = iStrategyRepository.getStrategyAwardRuleModelVOByStrategyIdAndAwardId(strategyId, awardId);
//
//        if(strategyAwardRuleModelVO.getRuleModels() != null && strategyAwardRuleModelVO.getInRaffleRuleModel().length != 0) {
//
//            ActionAfterFilterEntity<ActionAfterFilterEntity.FilterInRaffleEntity> actionAfterFilterEntityIn = null;
//            actionAfterFilterEntityIn = checkRaffleInFilter(raffleFactorEntity, strategyAwardRuleModelVO.getInRaffleRuleModel());
//
//            if (AfterFilterScenarioVO.TAKE_OVER.getCode().equals(actionAfterFilterEntityIn.getCode())) {
//                log.info("【临时日志】中奖中规则拦截，通过抽奖后规则 rule_luck_award 走兜底奖励。");
//                return RaffleAwardEntity.builder()
//                        .awardDesc("中奖中规则拦截，通过抽奖后规则 rule_luck_award 走兜底奖励。")
//                        .build();
//            }
//        }




    }

    private RaffleAwardEntity buildRaffleAwardEntity(Long strategyId, Long awardId, String awardConfig) {
        StrategyAwardEntity strategyAward = iStrategyRepository.queryStrategyAwardEntity(strategyId, awardId);
        return RaffleAwardEntity.builder()
                .awardId(awardId)
                .awardConfig(awardConfig)
                .sort(strategyAward.getSort())
                .build();
    }

    protected abstract ActionAfterFilterEntity<ActionAfterFilterEntity.FilterBeforeRaffleEntity> checkRaffleBeforeFilter(RaffleFactorEntity build, String ...logics);

    protected abstract ActionAfterFilterEntity<ActionAfterFilterEntity.FilterInRaffleEntity> checkRaffleInFilter(RaffleFactorEntity build, String ...logics);

    protected abstract DefaultChainFactory.StrategyAwardVO chainCheck(Long strategyId, String userId);

    protected abstract DefaultTreeFactory.StrategyAwardVO treeCheck(Long strategyId, String userId, Long awardId);
}
