package cn.bugstack.domain.strategy.service.rule.filter;


import cn.bugstack.domain.strategy.model.entity.ActionAfterFilterEntity;
import cn.bugstack.domain.strategy.model.entity.FilterMatterEntity;

/**
 * Description: 抽奖过滤逻辑接口
 * Author: yuki
 * CreateTime: 2025/9/10 20:49
 */

public interface ILogicFilter<T extends ActionAfterFilterEntity.RaffleEntity> {

    ActionAfterFilterEntity<T> filter(FilterMatterEntity filterMatterEntity);
}
