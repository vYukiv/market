package cn.bugstack.test.domain;


import cn.bugstack.domain.strategy.model.vo.*;
import cn.bugstack.domain.strategy.service.rule.tree.factory.DefaultTreeFactory;
import cn.bugstack.domain.strategy.service.rule.tree.factory.engine.ILogicTreeEngine;
import cn.bugstack.domain.strategy.service.rule.tree.factory.engine.impl.LogicTreeEngine;
import com.alibaba.fastjson.JSON;
import lombok.extern.slf4j.Slf4j;
import org.junit.Rule;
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

        RuleTreeNodeVo ruleLockNode = RuleTreeNodeVo.builder()
                .treeId(100001)
                .ruleKey("rule_lock")
                .ruleVale("1")
                .ruleDesc("用户抽到奖品后检测是否达到要求的抽奖次数")
                .treeNodeLineVoList(Arrays.asList(RuleTreeNodeLineVo.builder()
                                .ruleNodeFrom("rule_lock")
                                .ruleNodeTo("rule_stock")
                                .ruleLimitType(RuleLimitTypeVo.EQUAL)
                                .afterFilterScenarioVo(AfterFilterScenarioVo.TAKE_OVER)
                                .treeId(100001)
                                .build(),
                        RuleTreeNodeLineVo.builder()
                                .ruleNodeFrom("rule_lock")
                                .ruleNodeTo("rule_luck_award")
                                .ruleLimitType(RuleLimitTypeVo.EQUAL)
                                .afterFilterScenarioVo(AfterFilterScenarioVo.ALLOW)
                                .treeId(100001)
                                .build()))
                .build();

        RuleTreeNodeVo ruleStockNode = RuleTreeNodeVo.builder()
                .treeId(100001)
                .ruleKey("rule_stock")
                .ruleVale("1000")
                .ruleDesc("用户抽奖后检测是否有足够库存")
                .treeNodeLineVoList(null)
                .build();

        RuleTreeNodeVo ruleLuckAwardNode = RuleTreeNodeVo.builder()
                .treeId(100001)
                .ruleKey("rule_luck_award")
                .ruleVale("1,100")
                .ruleDesc("未通过rule_lock时返回的幸运奖励")
                .treeNodeLineVoList(null)
                .build();

        Map<String, RuleTreeNodeVo> ruleTreeNodeMap = new HashMap<>();
        ruleTreeNodeMap.put("rule_lock", ruleLockNode);
        ruleTreeNodeMap.put("rule_stock", ruleStockNode);
        ruleTreeNodeMap.put("rule_luck_award", ruleLuckAwardNode);

        RuleTreeVo ruleTreeVo = RuleTreeVo.builder()
                .treeId(100001)
                .treeDesc("抽奖中抽奖后规则树")
                .treeName("抽奖中抽奖后规则树")
                .treeRootNode("rule_lock")
                .treeNodeMap(ruleTreeNodeMap)
                .build();

        ILogicTreeEngine ilogicTreeEngine = defaultTreeFactory.openRuleTree(ruleTreeVo);

        DefaultTreeFactory.StrategyAwardData data = ilogicTreeEngine.process(10001L, "Yuki", 108L);

        log.info("测试结果：{}", JSON.toJSONString(data));
    }

}
