package cn.bugstack.infrastructure.persistent.po;


import lombok.Data;

import java.util.Date;

/**
 * Description: 奖品
 * Author: yuki
 * CreateTime: 2025/9/3 17:16
 */

@Data
public class Award {

    //自增id
    private Long id;

    //奖品id
    private Long awardId;

    //奖品对接标识
    private String awardKey;

    //奖品配置
    private String awardConfig;

    //奖品描述
    private String awardDesc;

    //奖品创建时间
    private Date createTime;

    //奖品更新时间
    private Date updateTime;




}
