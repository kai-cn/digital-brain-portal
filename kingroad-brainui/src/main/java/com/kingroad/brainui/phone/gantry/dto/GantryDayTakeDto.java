package com.kingroad.brainui.phone.gantry.dto;

import java.math.BigDecimal;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
@Data
@ApiModel(description = "门架抓拍流水情况dto")
public class GantryDayTakeDto {

	@ApiModelProperty("当日抓拍数")
	private BigDecimal dayTake;
	
	@ApiModelProperty("近一周抓拍流水误差")
	private BigDecimal weekTakeRate;
}
