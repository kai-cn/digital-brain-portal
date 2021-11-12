package com.kingroad.brainui.phone.gantry.dto;

import java.math.BigDecimal;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
@Data
@ApiModel(description = "管理中心误差率")
public class GantryOrgRateDto {

	@ApiModelProperty("管理中心名称")
	private String name;
	@ApiModelProperty("误差数")
	private BigDecimal num;
}
