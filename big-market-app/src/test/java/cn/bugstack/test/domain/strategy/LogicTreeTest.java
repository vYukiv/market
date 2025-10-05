package cn.bugstack.test.domain.strategy;


import cn.bugstack.domain.strategy.service.rule.tree.factory.DefaultTreeFactory;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import javax.annotation.Resource;

/**
 * Description: 决策树测试
 * Author: yuki
 * CreateTime: 2025/9/18 10:29
 */

@Slf4j
@SpringBootTest
@RunWith(SpringRunner.class)
public class LogicTreeTest {

    @Resource
    private DefaultTreeFactory defaultTreeFactory;

    @Test
    public void ruleTreeTest(){


    }

}
