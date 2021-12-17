package com.kingroad.brainui.pc.servicearea.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author yf
 * @date 2021/12/16
 */
@Data
@ApiModel(description = "服务区基础数据")
public class BaseDto {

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

    /**
     * 服务区名称
     */
    @ApiModelProperty("服务区名称")
    private String serviceName;

    /**
     * 经度
     */
    @ApiModelProperty("经度")
    private String longitude;

    /**
     * 纬度
     */
    @ApiModelProperty("纬度")
    private String latitude;
}
