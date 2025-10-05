package cn.bugstack.domain.activity.service.chain;


import cn.bugstack.domain.activity.model.entity.ActivityCountEntity;
import cn.bugstack.domain.activity.model.entity.ActivityEntity;
import cn.bugstack.domain.activity.model.entity.ActivitySkuEntity;

/**
 * Description: 活动责任链
 * Author: yuki
 * CreateTime: 2025/10/4 17:32
 */

public interface IActivityChain extends IActivityChainAmory{

    boolean logicJudgement(ActivitySkuEntity activitySkuEntity, ActivityEntity activityEntity, ActivityCountEntity activityCountEntity);

}
