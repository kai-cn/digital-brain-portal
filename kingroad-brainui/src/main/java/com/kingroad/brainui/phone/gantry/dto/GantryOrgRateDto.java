package com.kingroad.brainui.phone.gantry.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
@Data
@ApiModel(description = "管理中心误差率")
public class GantryOrgRateDto {

	@ApiModelProperty("管理中心名称")
	private String name;
	@ApiModelProperty("误差数")
	private BigDecimal num;
	@ApiModelProperty("误差率")
	private BigDecimal deviationRate;
}
