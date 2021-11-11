package com.kingroad.brainui.phone.carflow.dto;

import java.math.BigDecimal;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
@Data
@ApiModel(description = "日总通行车辆dto")
public class PhoneCarFlowDto {

	@ApiModelProperty("日期")
	private String date;
	
	@ApiModelProperty("总通行车辆")
	private BigDecimal flow;
	
	@ApiModelProperty("大车小标数量")
	private BigDecimal draySmallLabelCount;
	
	@ApiModelProperty("打车小标占比(单位: %)")
	private BigDecimal draySmallLabelPoint;
	
	@ApiModelProperty("u/j型车数量")
	private BigDecimal ujCarCount;
	
	@ApiModelProperty("u/j型车占比")
	private BigDecimal ujCarPoint;
}
