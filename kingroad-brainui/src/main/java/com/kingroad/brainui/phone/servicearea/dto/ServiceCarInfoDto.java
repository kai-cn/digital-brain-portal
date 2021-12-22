package com.kingroad.brainui.phone.servicearea.dto;

import java.math.BigDecimal;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "服务区停放车信息dto")
public class ServiceCarInfoDto {

	@ApiModelProperty("车牌号")
	private String carCode;
	
	@ApiModelProperty("车辆类型")
	private String carType;
	
	@ApiModelProperty("车辆类型名称")
	private String carTypeName;
	
	@ApiModelProperty("进入时间")
	private String inTime;
	
	@ApiModelProperty("停放时长(分钟)")
	private BigDecimal stopTime;
}
