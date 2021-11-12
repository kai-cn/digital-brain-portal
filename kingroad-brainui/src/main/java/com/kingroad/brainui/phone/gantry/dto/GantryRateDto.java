package com.kingroad.brainui.phone.gantry.dto;

import java.math.BigDecimal;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
@Data
@ApiModel(description = "门架误差dto")
public class GantryRateDto {
	
	@ApiModelProperty("门架名称")
	private String name;
	@ApiModelProperty("误差值")
	private BigDecimal num;
}
