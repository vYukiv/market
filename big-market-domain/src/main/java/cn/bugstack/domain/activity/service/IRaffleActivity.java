package cn.bugstack.domain.activity.service;


import cn.bugstack.domain.activity.model.entity.ActivityOrderEntity;
import cn.bugstack.domain.activity.model.entity.ActivityShopCartEntity;
import cn.bugstack.domain.activity.model.entity.SkuRechargeEntity;

/**
 * Description: 抽奖活动接口类
 * Author: yuki
 * CreateTime: 2025/9/29 22:17
 */

public interface IRaffleActivity {

    //ActivityOrderEntity createRaffleActivityOrder(ActivityShopCartEntity activityShopCartEntity);

    String createSkuRechargerOrder(SkuRechargeEntity skuRechargeEntity);

}
