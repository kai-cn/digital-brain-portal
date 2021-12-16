package com.kingroad.brainui.pc.servicearea.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author yf
 * @date 2021/12/16
 */
@Data
@ApiModel("营收请求参数")
public class ServiceAreaRevenueParam {

    /**
     * 服务区编码
     */
    @ApiModelProperty("服务区编码")
    private String serviceCode;
}
