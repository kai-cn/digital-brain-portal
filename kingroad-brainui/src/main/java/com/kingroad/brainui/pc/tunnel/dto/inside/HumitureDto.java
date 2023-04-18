package com.kingroad.brainui.pc.tunnel.dto.inside;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("温湿度设备")
public class HumitureDto {

    @ApiModelProperty("配电房名称")
    private String distributionName;

    @ApiModelProperty("温度")
    private String temp;

    @ApiModelProperty("湿度")
    private String humidity;

    @ApiModelProperty("0：无告警,1：有告警,2：无数据")
    private String state;

    @ApiModelProperty("红点状态  0：无,1：有")
    private String redPoint;
}
