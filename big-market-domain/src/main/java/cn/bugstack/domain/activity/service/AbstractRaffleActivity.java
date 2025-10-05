package cn.bugstack.domain.activity.service;


import cn.bugstack.domain.activity.model.aggregate.CreateOrderAggregate;
import cn.bugstack.domain.activity.model.entity.*;
import cn.bugstack.domain.activity.repository.IActivityRepository;
import cn.bugstack.domain.activity.service.chain.factory.ActivityChainFactory;
import cn.bugstack.types.enums.ResponseCode;
import cn.bugstack.types.exception.AppException;
import com.alibaba.fastjson.JSON;
import io.micrometer.core.instrument.util.StringUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * Description: 抽奖活动抽象类
 * Author: yuki
 * CreateTime: 2025/9/29 22:17
 */
@Slf4j
public abstract class AbstractRaffleActivity extends RaffleActivitySupport implements IRaffleActivity{

    public AbstractRaffleActivity(IActivityRepository iActivityRepository, ActivityChainFactory activityChainFactory){
        super(iActivityRepository, activityChainFactory);
    }

//    public ActivityOrderEntity createRaffleActivityOrder(ActivityShopCartEntity activityShopCartEntity){
//
//        ActivitySkuEntity activitySkuEntity = iActivityRepository.getActivitySkuEntityBySku(activityShopCartEntity.getSku());
//
//        ActivityEntity activityEntity = iActivityRepository.getActivityEntityByActivityId(activitySkuEntity.getActivityId());
//
//        ActivityCountEntity activityCountEntity = iActivityRepository.getActivityCountEntityByActivityCountId(activitySkuEntity.getActivityCountId());
//
//        log.info("查询结果：{} {} {}", JSON.toJSONString(activitySkuEntity), JSON.toJSONString(activityEntity), JSON.toJSONString(activityCountEntity));
//
//        return ActivityOrderEntity.builder().build();
//    }

    public String createSkuRechargerOrder(SkuRechargeEntity skuRechargeEntity){

        // 1. 参数校验
        String userId = skuRechargeEntity.getUserId();
        Long sku = skuRechargeEntity.getSku();
        String outBusinessNo = skuRechargeEntity.getOutBusinessNo();
        if (null == sku || StringUtils.isBlank(userId) || StringUtils.isBlank(outBusinessNo)) {
            throw new AppException(ResponseCode.ILLEGAL_PARAMETER.getCode(), ResponseCode.ILLEGAL_PARAMETER.getInfo());
        }

        ActivitySkuEntity activitySkuEntity = getActivitySkuEntityBySku(skuRechargeEntity.getSku());

        ActivityEntity activityEntity = getActivityEntityByActivityId(activitySkuEntity.getActivityId());

        ActivityCountEntity activityCountEntity = getActivityCountEntityByActivityCountId(activitySkuEntity.getActivityCountId());

        boolean success = activityChainFactory.openActivityChain().logicJudgement(activitySkuEntity, activityEntity, activityCountEntity);

        CreateOrderAggregate createOrderAggregate = buildOrderAggregate(skuRechargeEntity, activitySkuEntity, activityEntity, activityCountEntity);

        // 5. 保存订单
        saveOrder(createOrderAggregate);

        // 6. 返回单号
        return createOrderAggregate.getActivityOrderEntity().getOrderId();


    }

    protected abstract CreateOrderAggregate buildOrderAggregate(SkuRechargeEntity skuRechargeEntity, ActivitySkuEntity activitySkuEntity, ActivityEntity activityEntity, ActivityCountEntity activityCountEntity);

    protected abstract void saveOrder(CreateOrderAggregate createOrderAggregate);


}
