package cn.bugstack.test.domain;


import cn.bugstack.domain.strategy.model.vo.*;
import cn.bugstack.domain.strategy.service.rule.tree.factory.DefaultTreeFactory;
import cn.bugstack.domain.strategy.service.rule.tree.factory.engine.ILogicTreeEngine;
import com.alibaba.fastjson.JSON;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import javax.annotation.Resource;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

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
