package com.kingroad.brainui.phone.gantry.dto;

import java.math.BigDecimal;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "管理中心故障数dto")
public class GantryOrgFaultDto {

	@ApiModelProperty("管理中心")
	private String name;
	@ApiModelProperty("故障数量")
	private BigDecimal num;
}
