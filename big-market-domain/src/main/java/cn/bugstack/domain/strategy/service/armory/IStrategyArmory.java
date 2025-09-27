package cn.bugstack.domain.strategy.service.armory;


import cn.bugstack.domain.strategy.model.entity.StrategyAwardEntity;
import lombok.Builder;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Description: 策略装配库，负责初始化策略计算
 * Author: yuki
 * CreateTime: 2025/9/4 15:29
 */

public interface IStrategyArmory {

    void assembleLotteryStrategy(String strategy_id, List<StrategyAwardEntity> strategyAwardEntities);

    Boolean assembleLotteryStrategy(Long strategy_id);

    void cacheStrategyAwardStock(List<StrategyAwardEntity> strategyAwardEntities);

}
