package cn.bugstack.domain.strategy.service.armory;


import cn.bugstack.domain.strategy.model.entity.StrategyAwardEntity;

import java.util.List;

/**
 * Description: 抽奖调度接口
 * Author: yuki
 * CreateTime: 2025/9/7 22:29
 */


public interface IStrategyDispatch {


    Long getLotteryResult(Long strategyId);

    Long getLotteryResult(Long strategyId, Integer weight);

    boolean substractAwardStock(String cacheKey);

}
