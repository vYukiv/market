package cn.bugstack.domain.strategy.service;


import cn.bugstack.domain.strategy.model.entity.StrategyAwardEntity;

import java.util.List;

/**
 * Description: 抽奖奖品相关接口
 * Author: yuki
 * CreateTime: 2025/9/23 21:08
 */

public interface IRaffleAward {

    List<StrategyAwardEntity> getRaffleAwardList(Long strategyId);

}
