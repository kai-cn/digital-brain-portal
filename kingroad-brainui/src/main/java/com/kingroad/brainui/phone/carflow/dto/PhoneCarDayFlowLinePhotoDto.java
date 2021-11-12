package com.kingroad.brainui.phone.carflow.dto;

import java.math.BigDecimal;
import java.util.List;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
@Data
@ApiModel(description = "出入口车流量时间折线图dto")
public class PhoneCarDayFlowLinePhotoDto {
	
	@ApiModelProperty("当日入口车流量集")
	private List<BigDecimal> dayInflow;
	
	@ApiModelProperty("当日出口车流量集")
	private List<BigDecimal> dayOutflow;
	
	@ApiModelProperty("当日入口车流量集")
	private List<BigDecimal> weekInflow;
	
	@ApiModelProperty("当日入口车流量集")
	private List<BigDecimal> weekOutflow;
	
	@ApiModelProperty("时间集")
	private List<String> time;
}
