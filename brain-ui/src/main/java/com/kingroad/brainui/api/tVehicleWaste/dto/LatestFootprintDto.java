package com.kingroad.brainui.api.tVehicleWaste.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotEmpty;

@Data
@ApiModel(description = "最新足迹")
public class LatestFootprintDto {
    @NotEmpty
    @ApiModelProperty("车牌号")
    private String vehiclePlate;
    @NotEmpty
    @ApiModelProperty("车牌颜色:0-蓝色 1-黄色 2-黑色 3-白色 4-渐变绿色 5-黄绿双拼色 6-蓝白渐变色 7-临时牌照 9-未确定 11-绿色 12-红色")
    private Integer vehicleColor;
}
