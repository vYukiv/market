package cn.bugstack.types.model;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Description: api返回响应
 * Author: yuki
 * CreateTime: 2025/9/23 17:02
 */

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Response<T> {

    private String code;

    private String info;

    private T data;

}
