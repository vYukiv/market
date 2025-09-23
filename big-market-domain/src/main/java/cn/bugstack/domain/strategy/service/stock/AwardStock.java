package cn.bugstack.domain.strategy.service.stock;


import cn.bugstack.domain.strategy.model.vo.StrategyAwardVO;
import cn.bugstack.domain.strategy.repository.IStrategyRepository;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * Description: 奖品库存处理类
 * Author: yuki
 * CreateTime: 2025/9/21 11:30
 */

@Service
public class AwardStock implements IAwardStock{

    @Resource
    private IStrategyRepository iStrategyRepository;

    public StrategyAwardVO takeStrategyAwardQueueValue() throws InterruptedException{
        return iStrategyRepository.takeStrategyAwardQueueValue();
    }

    @Override
    public void updateStrategyAwardStock(StrategyAwardVO strategyAwardVO){
        iStrategyRepository.updateAwardStock(strategyAwardVO.getStrategyId(), strategyAwardVO.getAwardId());
    }

}
