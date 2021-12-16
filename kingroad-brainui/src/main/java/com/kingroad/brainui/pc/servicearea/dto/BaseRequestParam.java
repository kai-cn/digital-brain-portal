package com.kingroad.brainui.pc.servicearea.dto;


import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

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
    @ApiModelProperty("服务区编码")
    private String serviceCode;

    /**
     * 服务区唯一编码
     */
    @ApiModelProperty("服务区唯一编码")
    private String idCard;
}
