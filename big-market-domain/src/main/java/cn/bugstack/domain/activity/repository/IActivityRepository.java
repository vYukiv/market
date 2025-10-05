package cn.bugstack.domain.activity.repository;


import cn.bugstack.domain.activity.model.aggregate.CreateOrderAggregate;
import cn.bugstack.domain.activity.model.entity.ActivityCountEntity;
import cn.bugstack.domain.activity.model.entity.ActivityEntity;
import cn.bugstack.domain.activity.model.entity.ActivitySkuEntity;

/**
 * Description: 活动仓储接口
 * Author: yuki
 * CreateTime: 2025/9/29 17:03
 */

public interface IActivityRepository {

    ActivitySkuEntity getActivitySkuEntityBySku(Long sku);

    ActivityEntity getActivityEntityByActivityId(Long activityId);

    ActivityCountEntity getActivityCountEntityByActivityCountId(Long activityCountId);

    void saveOrder(CreateOrderAggregate createOrderAggregate);
}
