package cn.bugstack.domain.activity.service.chain.impl;


import cn.bugstack.domain.activity.model.entity.ActivityCountEntity;
import cn.bugstack.domain.activity.model.entity.ActivityEntity;
import cn.bugstack.domain.activity.model.entity.ActivitySkuEntity;
import cn.bugstack.domain.activity.service.chain.AbstractActivityChain;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

/**
 * Description: 活动责任链sku库存检测节点
 * Author: yuki
 * CreateTime: 2025/10/4 17:55
 */

@Slf4j
@Component("sku_stock_activity_chain")
public class SkuStockActivityChain extends AbstractActivityChain {

    @Override
    public boolean logicJudgement(ActivitySkuEntity activitySkuEntity, ActivityEntity activityEntity, ActivityCountEntity activityCountEntity){
        log.info("活动责任链-商品库存处理【校验&扣减】开始。");
        return true;
    }

}
