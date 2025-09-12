package cn.bugstack.infrastructure.persistent.dao;


import cn.bugstack.infrastructure.persistent.po.StrategyRule;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * Description: 策略和奖品规则数据传输对象
 * Author: yuki
 * CreateTime: 2025/9/3 17:31
 */

@Mapper
public interface IStrategyRuleDao {

    String queryStrategyRuleValue(StrategyRule strategyRule);

    List<StrategyRule> queryStrategyRuleList();

    StrategyRule queryStrategyRuleByStrategyIdAndRuleModel(@Param("strategyId") Long strategyId, @Param("ruleModel") String ruleModel);
}
