package com.kingroad.brainui.pc.tollage.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "治超车辆实体类 - 列表")
public class OverGovernanceVehicleDto {

    private String id;

    @ApiModelProperty("车牌号")
    private String plateNo;

    @ApiModelProperty("车型")
    private String plateType;

    @ApiModelProperty("车货总质量:kg")
    private String totalWeight;

    @ApiModelProperty("超限超载率")
    private String overloadRate;

    @ApiModelProperty("称重时间")
    private String weighTime;
}
