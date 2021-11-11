package com.kingroad.brainui.phone.gantry.dto;

import java.math.BigDecimal;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
@Data
@ApiModel(description = "当日车辆状况dto")
public class GantryCarDataDto {

	@ApiModelProperty("当日通行车辆")
	private BigDecimal dayCar;
	
	@ApiModelProperty("当日大车小标车辆")
	private BigDecimal daySmallMark;
}
