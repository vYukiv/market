package cn.bugstack.domain.activity.service;


import cn.bugstack.domain.activity.model.entity.*;
import cn.bugstack.domain.activity.repository.IActivityRepository;
import com.alibaba.fastjson.JSON;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * Description: 抽奖活动抽象类
 * Author: yuki
 * CreateTime: 2025/9/29 22:17
 */
@Slf4j
public class AbstractRaffleActivity implements IRaffleActivity{

    private IActivityRepository iActivityRepository;

    public AbstractRaffleActivity(IActivityRepository iActivityRepository){
        this.iActivityRepository = iActivityRepository;
    }

    public ActivityOrderEntity createRaffleActivityOrder(ActivityShopCartEntity activityShopCartEntity){

        ActivitySkuEntity activitySkuEntity = iActivityRepository.getActivityEntityBySku(activityShopCartEntity.getSku());

        ActivityEntity activityEntity = iActivityRepository.getActivityEntityByActivityId(activitySkuEntity.getActivityId());

        ActivityCountEntity activityCountEntity = iActivityRepository.getActivityCountEntityByActivityCountId(activitySkuEntity.getActivityCountId());

        log.info("查询结果：{} {} {}", JSON.toJSONString(activitySkuEntity), JSON.toJSONString(activityEntity), JSON.toJSONString(activityCountEntity));

        return ActivityOrderEntity.builder().build();
    }


}
