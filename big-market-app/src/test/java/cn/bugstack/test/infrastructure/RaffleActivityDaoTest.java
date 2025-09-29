package cn.bugstack.test.infrastructure;


import cn.bugstack.infrastructure.persistent.dao.IRaffleActivityDao;
import cn.bugstack.infrastructure.persistent.po.RaffleActivity;
import com.alibaba.fastjson.JSON;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import javax.annotation.Resource;

/**
 * Description: 抽奖后动DAO测试
 * Author: yuki
 * CreateTime: 2025/9/27 19:02
 */

@Slf4j
@SpringBootTest
public class RaffleActivityDaoTest {

    @Resource
    private IRaffleActivityDao iRaffleActivityDao;

    @Test
    public void test_queryActivityByActivityId(){
        RaffleActivity raffleActivity = iRaffleActivityDao.queryRaffleActivityByActivityId(100301L);
        log.info("result is : {}", JSON.toJSONString(raffleActivity));
    }
}
