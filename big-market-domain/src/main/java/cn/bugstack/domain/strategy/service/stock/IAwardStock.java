package cn.bugstack.domain.strategy.service.stock;


import cn.bugstack.domain.strategy.model.vo.StrategyAwardVO;

/**
 * Description: 奖品库存接口
 * Author: yuki
 * CreateTime: 2025/9/21 11:30
 */

public interface IAwardStock {

    StrategyAwardVO takeStrategyAwardQueueValue() throws InterruptedException;

    void updateStrategyAwardStock(StrategyAwardVO strategyAwardVO);

}
