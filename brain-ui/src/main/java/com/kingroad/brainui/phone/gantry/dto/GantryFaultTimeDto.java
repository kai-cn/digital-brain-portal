package com.kingroad.brainui.phone.gantry.dto;

import java.math.BigDecimal;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "门架故障时长dto")
public class GantryFaultTimeDto {
	@ApiModelProperty("门架名称")
	private String name;
	@ApiModelProperty("时长")
	private BigDecimal num;
}
