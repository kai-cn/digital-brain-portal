package com.kingroad.brainui.web.alarm.dto;

import javax.validation.constraints.NotEmpty;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
@Data
@ApiModel(description = "拥堵信息详情查询")
public class CongestionQueryDto {

	@NotEmpty
	@ApiModelProperty(value = "拥堵编号", required = true)
	private String code;
	
	@ApiModelProperty(value = "告警类型[3:高德拥堵类型, 4:路段拥堵类型]", required = true)
	private String alarmType;
}
