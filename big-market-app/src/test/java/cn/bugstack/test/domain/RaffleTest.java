package cn.bugstack.test.domain;


import cn.bugstack.domain.strategy.model.entity.RaffleAwardEntity;
import cn.bugstack.domain.strategy.model.entity.RaffleFactorEntity;
import cn.bugstack.domain.strategy.service.raffle.IRaffleStrategy;
import cn.bugstack.domain.strategy.service.rule.filter.RuleLockLogicFilter;
import cn.bugstack.domain.strategy.service.rule.filter.RuleWeightLogicFilter;
import com.alibaba.fastjson.JSON;
import lombok.extern.slf4j.Slf4j;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.util.ReflectionTestUtils;

import javax.annotation.Resource;
import java.util.concurrent.CountDownLatch;

/**
 * Description: 抽奖测试
 * Author: yuki
 * CreateTime: 2025/9/12 14:25
 */

@Slf4j
@SpringBootTest
@RunWith(SpringRunner.class)
public class RaffleTest {

    @Resource
    IRaffleStrategy iRaffleStrategy;

    @Resource
    RuleWeightLogicFilter ruleWeightLogicFilter;

    @Resource
    RuleLockLogicFilter ruleLockLogicFilter;


    @Before
    public void setUpForRaffleCount(){
        ReflectionTestUtils.setField(ruleLockLogicFilter, "raffleCount", 1);
    }


    @Before
    public void setUpForUserScore(){
        ReflectionTestUtils.setField(ruleWeightLogicFilter, "userScore", 1000L);
    }

    @Test
    public void test_performRaffle() throws Exception{
        RaffleFactorEntity raffleFactorEntity = RaffleFactorEntity.builder()
                .userId("xiaofuge")
                .strategyId(10001L)
                .build();

        RaffleAwardEntity raffleAwardEntity = iRaffleStrategy.performRaffle(raffleFactorEntity);

        log.info("请求参数：{}", JSON.toJSONString(raffleFactorEntity));
        log.info("测试结果：{}", JSON.toJSONString(raffleAwardEntity));

        // 等待 UpdateAwardStockJob 消费队列
        new CountDownLatch(1).await();
    }

    @Test
    public void test_performRaffle_blacklist() {
        RaffleFactorEntity raffleFactorEntity = RaffleFactorEntity.builder()
                .userId("user003")  // 黑名单用户 user001,user002,user003
                .strategyId(10001L)
                .build();

        RaffleAwardEntity raffleAwardEntity = iRaffleStrategy.performRaffle(raffleFactorEntity);

        log.info("请求参数：{}", JSON.toJSONString(raffleFactorEntity));
        log.info("测试结果：{}", JSON.toJSONString(raffleAwardEntity));
    }

    @Test
    public void test_ruleLockRaffle() {
        RaffleFactorEntity raffleFactorEntity = RaffleFactorEntity.builder()
                .userId("xiaofuge")
                .strategyId(10001L)
                .build();

        for(int i = 0; i < 10; i++){
            RaffleAwardEntity raffleAwardEntity = iRaffleStrategy.performRaffle(raffleFactorEntity);

            log.info("请求参数：{}", JSON.toJSONString(raffleFactorEntity));
            log.info("测试结果：{}", JSON.toJSONString(raffleAwardEntity));
        }
    }





}
