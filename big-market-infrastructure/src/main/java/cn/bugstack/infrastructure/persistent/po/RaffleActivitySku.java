package cn.bugstack.infrastructure.persistent.po;


import lombok.Data;

import java.util.Date;

/**
 * Description: 抽奖活动sku
 * Author: yuki
 * CreateTime: 2025/9/29 16:00
 */

@Data
public class RaffleActivitySku {

    private Long id;

    private Long sku;

    private Long activityId;

    private Long activityCountId;

    private Integer stockCount;

    private Integer stockCountSurplus;

    private Date createTime;

    private Date updateTime;


}
