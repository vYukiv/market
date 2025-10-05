package cn.bugstack.domain.activity.service.chain.factory;


import cn.bugstack.domain.activity.service.chain.IActivityChain;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * Description: 活动责任链工厂类
 * Author: yuki
 * CreateTime: 2025/10/4 18:03
 */

@Slf4j
@Service
public class ActivityChainFactory {

    private final IActivityChain iActivityChain;

    public ActivityChainFactory(Map<String, IActivityChain> activityChainGroup){
       iActivityChain = activityChainGroup.get(chainType.base_activity_chain.getCode());
       iActivityChain.appendNext(activityChainGroup.get(chainType.sku_stock_activity_chain.getCode()));
    }

    public IActivityChain openActivityChain(){
        return this.iActivityChain;
    }

    @Getter
    @AllArgsConstructor
    public enum chainType{

        base_activity_chain("base_activity_chain", "活动责任链基础节点"),
        sku_stock_activity_chain("sku_stock_activity_chain", "活动责任链sku库存检测节点"),
        ;

        private final String code;

        private final String info;
    }

}
