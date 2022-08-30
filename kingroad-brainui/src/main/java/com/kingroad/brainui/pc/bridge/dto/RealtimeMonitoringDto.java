package com.kingroad.brainui.pc.bridge.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("桥梁实时监测数据")
public class RealtimeMonitoringDto {

    @ApiModelProperty("桥梁编码")
    private String bridgeCode;

    @ApiModelProperty("桥梁名称")
    private String bridgeName;

    @ApiModelProperty("超载量")
    private String overLoad;

    @ApiModelProperty("时间")
    private String time;
}
