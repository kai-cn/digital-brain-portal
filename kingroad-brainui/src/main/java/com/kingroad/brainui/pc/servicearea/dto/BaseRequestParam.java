package com.kingroad.brainui.pc.servicearea.dto;


import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotEmpty;

/**
 * @author yf
 * @date 2021/12/16
 */
@Data
@ApiModel("基础请求参数")
public class BaseRequestParam {

    /**
     * 服务区编码
     */
    @NotEmpty
    @ApiModelProperty(value = "服务区编码")
    private String serviceCode;
}
