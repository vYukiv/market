package cn.bugstack.domain.activity.model.entity;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Description: 活动sku充值实体类
 * Author: yuki
 * CreateTime: 2025/10/4 17:16
 */

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SkuRechargeEntity {

    private String userId;

    private Long sku;

    private String outBusinessNo;

}
