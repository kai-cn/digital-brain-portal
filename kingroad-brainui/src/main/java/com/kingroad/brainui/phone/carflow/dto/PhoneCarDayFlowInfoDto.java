package com.kingroad.brainui.phone.carflow.dto;

import java.math.BigDecimal;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "单 / 月 日车流dto")
public class PhoneCarDayFlowInfoDto {

	@ApiModelProperty("日期")
	private String date;
	
	@ApiModelProperty("入口流量")
	private BigDecimal averageIn;
	
	@ApiModelProperty("是否入口高峰")
	private boolean inBoss;
	
	@ApiModelProperty("出口流量")
	private BigDecimal averageOut;
	
	@ApiModelProperty("是否出口高峰")
	private boolean outBoss;
	
	@ApiModelProperty("总车流量")
	private BigDecimal averageTotal;
	
	@ApiModelProperty("是否总高峰")
	private boolean totalBoss;
	
	@ApiModelProperty("日增长数")
	private BigDecimal growth;
	
	@ApiModelProperty("增长率(单位: %)")
	private BigDecimal growthRate;
}
