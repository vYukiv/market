package cn.bugstack.trigger.api.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Description: 获取抽奖奖品类表请求数据传输类
 * Author: yuki
 * CreateTime: 2025/9/23 17:11
 */

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RaffleAwardListRequestDTO {

    private Long strategyId;

}
