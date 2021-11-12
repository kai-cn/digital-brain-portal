package com.kingroad.brainui.web.alarm.dto;

import javax.validation.constraints.NotEmpty;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "告警类型查询信息")
public class AlarmTypeQueryDto {

	@NotEmpty
	@ApiModelProperty(value = "警告类型[1:车辆告警类型, 2:救援类型, 3:高德拥堵类型断面类型, 4:断面类型]", required = true)
	private String aralmType;
}
