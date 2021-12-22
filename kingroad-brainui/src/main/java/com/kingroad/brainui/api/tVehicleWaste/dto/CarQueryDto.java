package com.kingroad.brainui.api.tVehicleWaste.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("车辆轨迹查询")
public class CarQueryDto {

	@ApiModelProperty("车牌号")
	private String carNo;
	@ApiModelProperty("颜色代号[0:蓝, 1:黄, 2:黑, 3:白, 4:渐变绿, 5:黄绿双拼, 6:蓝白渐变, 7:临时, 9:未确定, 11:绿, 12:红]")
	private String carColorCode;
}
