package cn.bugstack.trigger.api.dto;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Description: 抽奖响应数据传输对象
 * Author: yuki
 * CreateTime: 2025/9/23 17:18
 */

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class RaffleResponseDTO {

    private Long awardId;

    private Integer awardIndex;

}
