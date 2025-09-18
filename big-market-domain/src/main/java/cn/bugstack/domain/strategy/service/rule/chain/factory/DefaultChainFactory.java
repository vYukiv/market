package cn.bugstack.domain.strategy.service.rule.chain.factory;


import cn.bugstack.domain.strategy.model.entity.StrategyEntity;
import cn.bugstack.domain.strategy.repository.IStrategyRepository;
import cn.bugstack.domain.strategy.service.rule.chain.ILogicChain;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * Description: 默认责任链工厂
 * Author: yuki
 * CreateTime: 2025/9/16 16:36
 */

@Service
public class DefaultChainFactory {

    private final Map<String, ILogicChain> iLogicChainMap;

    private final IStrategyRepository iStrategyRepository;

    public DefaultChainFactory(Map<String, ILogicChain> iLogicChainMap, IStrategyRepository iStrategyRepository){
        this.iLogicChainMap = iLogicChainMap;
        this.iStrategyRepository = iStrategyRepository;
    }

    public ILogicChain openLogicChain(Long strategyId){

        StrategyEntity strategyEntity = iStrategyRepository.getStrategyEntityByStrategyId(strategyId);

        String[] ruleModels = strategyEntity.getRuleModels();

        if(ruleModels == null || ruleModels.length == 0){
            return iLogicChainMap.get("default");
        }

        ILogicChain firstNode = iLogicChainMap.get(ruleModels[0]);
        ILogicChain current = firstNode;
        for(int i = 1; i < ruleModels.length; i++){
            current = current.appendNext(iLogicChainMap.get(ruleModels[i]));
        }

        current.appendNext(iLogicChainMap.get("default"));

        return firstNode;

    }




}
