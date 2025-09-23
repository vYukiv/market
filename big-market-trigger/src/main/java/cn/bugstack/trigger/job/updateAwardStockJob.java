package cn.bugstack.trigger.job;


import cn.bugstack.domain.strategy.model.vo.StrategyAwardVO;
import cn.bugstack.domain.strategy.repository.IStrategyRepository;
import cn.bugstack.domain.strategy.service.stock.IAwardStock;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

/**
 * Description: 更新奖品库存类
 * Author: yuki
 * CreateTime: 2025/9/21 11:26
 */
@Slf4j
@Component
public class updateAwardStockJob {

    @Resource
    private IAwardStock iAwardStock;

    @Resource
    private IStrategyRepository iStrategyRepository;

    @Scheduled(cron = "0/5 * * * * ?")
    public void exec(){

        try {
            StrategyAwardVO strategyAwardVO = iAwardStock.takeStrategyAwardQueueValue();
            if (strategyAwardVO == null) return;
            log.info("定时任务，更新奖品消耗库存 strategyId:{} awardId:{}", strategyAwardVO.getStrategyId(), strategyAwardVO.getAwardId());
            iAwardStock.updateStrategyAwardStock(strategyAwardVO);
        }catch (Exception e){
            log.error("定时任务，更新奖品消耗库存失败", e);
        }

    }

}
