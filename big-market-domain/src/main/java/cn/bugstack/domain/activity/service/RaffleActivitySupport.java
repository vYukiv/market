package cn.bugstack.domain.activity.service;


import cn.bugstack.domain.activity.model.entity.ActivityCountEntity;
import cn.bugstack.domain.activity.model.entity.ActivityEntity;
import cn.bugstack.domain.activity.model.entity.ActivitySkuEntity;
import cn.bugstack.domain.activity.repository.IActivityRepository;
import cn.bugstack.domain.activity.service.chain.factory.ActivityChainFactory;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * Description: 抽奖活动支持工具类
 * Author: yuki
 * CreateTime: 2025/10/4 17:19
 */

public class RaffleActivitySupport {


    protected IActivityRepository iActivityRepository;

    protected ActivityChainFactory activityChainFactory;

    public RaffleActivitySupport(IActivityRepository iActivityRepository, ActivityChainFactory activityChainFactory){
        this.iActivityRepository = iActivityRepository;
        this.activityChainFactory = activityChainFactory;
    }


    public ActivitySkuEntity getActivitySkuEntityBySku(Long sku){
        return iActivityRepository.getActivitySkuEntityBySku(sku);
    }

    public ActivityEntity getActivityEntityByActivityId(Long activityId){
        return iActivityRepository.getActivityEntityByActivityId(activityId);
    }

    public ActivityCountEntity getActivityCountEntityByActivityCountId(Long activityCountId){
        return iActivityRepository.getActivityCountEntityByActivityCountId(activityCountId);
    }

}
