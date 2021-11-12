package com.kingroad.brainui.phone.carflow.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
@Data
@ApiModel(description = "手机车流趋势折线信息dto")
public class PhoneCarFlowTrendLineDto {

	@ApiModelProperty("日")
	private CarFlowLineDto dayFlow;
	
	@ApiModelProperty("月")
	private CarFlowLineDto monthFlow;
	
	@ApiModelProperty("年")
	private CarFlowLineDto yearFlow;
	
	@ApiModelProperty("国庆")
	private CarFlowLineDto nationalFlow;
	
	@ApiModelProperty("中秋")
	private CarFlowLineDto midAutumnFlow;
	
	@ApiModelProperty("端午")
	private CarFlowLineDto dragonFlow;
	
	@ApiModelProperty("五一")
	private CarFlowLineDto mayDayFlow;
	
	@ApiModelProperty("清明")
	private CarFlowLineDto memorialFlow;
	
	@ApiModelProperty("春节")
	private CarFlowLineDto chineseNewYearFlow;
	
	@ApiModelProperty("元旦")
	private CarFlowLineDto newYearFlow;
	
}
