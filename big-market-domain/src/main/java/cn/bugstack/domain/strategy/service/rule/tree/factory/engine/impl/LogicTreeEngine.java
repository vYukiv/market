package cn.bugstack.domain.strategy.service.rule.tree.factory.engine.impl;


import cn.bugstack.domain.strategy.model.VO.*;
import cn.bugstack.domain.strategy.service.rule.tree.ILogicTree;
import cn.bugstack.domain.strategy.service.rule.tree.factory.DefaultTreeFactory;
import cn.bugstack.domain.strategy.service.rule.tree.factory.engine.ILogicTreeEngine;

import java.util.List;
import java.util.Map;

/**
 * Description: 决策树引擎实现
 * Author: yuki
 * CreateTime: 2025/9/17 21:02
 */

public class LogicTreeEngine implements ILogicTreeEngine {

    private RuleTreeVO ruleTreeVo;

    private Map<String, ILogicTree> iLogicTreeGroup;

    public LogicTreeEngine(Map<String, ILogicTree> iLogicTreeGroup, RuleTreeVO ruleTreeVo){
        this.ruleTreeVo = ruleTreeVo;
        this.iLogicTreeGroup = iLogicTreeGroup;
    }

    public DefaultTreeFactory.StrategyAwardVO process(Long strategyId, String userId, Long awardId){


        DefaultTreeFactory.StrategyAwardVO strategyAwardVO = null;

        //通过根节点获取规则和节点映射
        String nextNode = ruleTreeVo.getTreeRootNode();
        Map<String, RuleTreeNodeVO> treeNodeVoMap = ruleTreeVo.getTreeNodeMap();

        //获取根节点
        RuleTreeNodeVO ruleTreeNodeVO = treeNodeVoMap.get(nextNode);

        while(nextNode != null){
            //拿到当前树节点的规则所对应的实际逻辑节点
            ILogicTree logicTreeNode = iLogicTreeGroup.get(nextNode);

            //当前节点进行规则判断
            DefaultTreeFactory.AftercheckVO actionAfterTreeNode = logicTreeNode.logic(strategyId, userId, awardId, ruleTreeNodeVO.getRuleValue());
            AfterFilterScenarioVO afterFilterScenarioVo = actionAfterTreeNode.getAfterFilterScenarioVo();
            strategyAwardVO = actionAfterTreeNode.getStrategyAwardVO();

            //获取当前节点的所有向下分支
            List<RuleTreeNodeLineVO> curNodeLineList = ruleTreeNodeVO.getTreeNodeLineVOList();

            nextNode = nextNode(afterFilterScenarioVo.getCode(), curNodeLineList);

            ruleTreeNodeVO = treeNodeVoMap.get(nextNode);
        }

        return strategyAwardVO;

    }

    public String nextNode(String matter, List<RuleTreeNodeLineVO> curNodelineList){

        if(curNodelineList == null || curNodelineList.isEmpty()) return null;
        for(RuleTreeNodeLineVO line : curNodelineList){
            if(decisionLogic(matter, line)){
                return line.getRuleNodeTo();
            }
        }
        return null;

        // throw new RuntimeException("决策树引擎，nextNode 计算失败，未找到可执行节点！");
    }


    public boolean decisionLogic(String matterValue, RuleTreeNodeLineVO nodeLine) {
        switch (nodeLine.getRuleLimitType()) {
            case EQUAL:
                return matterValue.equals(nodeLine.getAfterFilterScenarioVo().getCode());
            // 以下规则暂时不需要实现
            case GT:
            case LT:
            case GE:
            case LE:
            default:
                return false;
        }
    }

}
