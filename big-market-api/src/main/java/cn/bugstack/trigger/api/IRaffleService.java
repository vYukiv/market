package cn.bugstack.trigger.api;


import cn.bugstack.trigger.api.dto.RaffleAwardListRequestDTO;
import cn.bugstack.trigger.api.dto.RaffleAwardListResponseDTO;
import cn.bugstack.trigger.api.dto.RaffleRequestDTO;
import cn.bugstack.trigger.api.dto.RaffleResponseDTO;
import cn.bugstack.types.model.Response;

import java.util.List;

/**
 * Description: 抽奖相关服务
 * Author: yuki
 * CreateTime: 2025/9/23 17:01
 */

public interface IRaffleService {

    public Response<Boolean> raffleAmory(Long strategyId);

    public Response<List<RaffleAwardListResponseDTO>> getRaffleAwardList(RaffleAwardListRequestDTO raffleAwardListRequestDTO);

    public Response<RaffleResponseDTO> getRaffleResult(RaffleRequestDTO raffleRequestDTO);


}
