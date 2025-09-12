package cn.bugstack.infrastructure.persistent.dao;

import cn.bugstack.infrastructure.persistent.po.Strategy;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * Description: 策略数据传输对象
 * Author: yuki
 * CreateTime: 2025/9/3 17:30
 */

@Mapper
public interface IStrategyDao {

    Strategy queryStrategyByStrategyId(Long strategyId);

    List<Strategy> queryStrategyList();
}
