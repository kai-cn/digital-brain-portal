package com.kingroad.brainui.phone.gantry.dto;

import java.math.BigDecimal;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "设备故障情况dto")
public class GantryTakeDeviceDto {
	
	@ApiModelProperty("当日设备故障")
	private BigDecimal dayFault;
	@ApiModelProperty("当日设备时长")
	private BigDecimal faultTime;
}
