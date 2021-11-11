package com.kingroad.brainui.phone.gantry.dto;

import java.math.BigDecimal;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
@Data
@ApiModel(description = "异常车辆数量dto")
public class AbCarRankDto {

	@ApiModelProperty("名称")
	private String name;
	
	@ApiModelProperty("数量")
	private BigDecimal num;
}
