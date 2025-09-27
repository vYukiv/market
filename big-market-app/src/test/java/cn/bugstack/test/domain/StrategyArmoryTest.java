package cn.bugstack.test.domain;


import cn.bugstack.domain.strategy.service.armory.IStrategyArmory;
import cn.bugstack.domain.strategy.service.armory.IStrategyDispatch;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

/**
 * Description: StrategyArmory测试
 * Author: yuki
 * CreateTime: 2025/9/7 20:35
 */

@Slf4j
@RunWith(SpringRunner.class)
@SpringBootTest

public class StrategyArmoryTest {

    @Resource
    private IStrategyDispatch iStrategyDispatch;

    @Resource
    private  IStrategyArmory iStrategyArmory;

    @Test
    public void lotteryTest(){
        Long strategyId = 100001L;
        iStrategyArmory.assembleLotteryStrategy(strategyId);
    }

    @Test
    public void lotteryResultTest(){

        Long strategyId = 100001L;
        Integer weight = 4500;
        for(int i = 0; i < 10; i++) {
            log.info("lottery result is{}", iStrategyDispatch.getLotteryResult(strategyId,weight));
        }
    }


}
