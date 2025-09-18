package cn.bugstack.domain.strategy.service.rule.tree.factory;


import cn.bugstack.domain.strategy.model.vo.AfterFilterScenarioVo;
import cn.bugstack.domain.strategy.model.vo.RuleTreeNodeVo;
import cn.bugstack.domain.strategy.model.vo.RuleTreeVo;
import cn.bugstack.domain.strategy.service.rule.tree.ILogicTree;
import cn.bugstack.domain.strategy.service.rule.tree.factory.engine.ILogicTreeEngine;
import cn.bugstack.domain.strategy.service.rule.tree.factory.engine.impl.LogicTreeEngine;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * Description: 决策树工厂
 * Author: yuki
 * CreateTime: 2025/9/17 20:59
 */

@Service
@Slf4j

public class DefaultTreeFactory {

    private Map<String, ILogicTree> iLogicTreeNodeGroup;

    public DefaultTreeFactory(Map<String,ILogicTree> iLogicTreeNodeGroup){
        this.iLogicTreeNodeGroup = iLogicTreeNodeGroup;
    }

    public ILogicTreeEngine openRuleTree(RuleTreeVo ruleTreeVo){
        return new LogicTreeEngine(iLogicTreeNodeGroup, ruleTreeVo);
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class StrategyAwardData{

        private Long awardId;

        private String awardValue;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ActionAfterTreeNode{

        private StrategyAwardData strategyAwardData;

        private AfterFilterScenarioVo afterFilterScenarioVo;
    }
}
