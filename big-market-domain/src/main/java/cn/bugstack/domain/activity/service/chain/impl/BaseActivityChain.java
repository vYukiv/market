package cn.bugstack.domain.activity.service.chain.impl;


import cn.bugstack.domain.activity.model.entity.ActivityCountEntity;
import cn.bugstack.domain.activity.model.entity.ActivityEntity;
import cn.bugstack.domain.activity.model.entity.ActivitySkuEntity;
import cn.bugstack.domain.activity.service.chain.AbstractActivityChain;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Service;

/**
 * Description: 活动责任链基础节点
 * Author: yuki
 * CreateTime: 2025/10/4 17:55
 */

@Slf4j
@Component("base_activity_chain")
public class BaseActivityChain extends AbstractActivityChain {

    @Override
    public boolean logicJudgement(ActivitySkuEntity activitySkuEntity, ActivityEntity activityEntity, ActivityCountEntity activityCountEntity){
        log.info("活动责任链-基础信息【有效期、状态】校验开始。");
        return this.next().logicJudgement(activitySkuEntity, activityEntity, activityCountEntity);
    }

}
