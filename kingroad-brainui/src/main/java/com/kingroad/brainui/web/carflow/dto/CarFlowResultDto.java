package com.kingroad.brainui.web.carflow.dto;

import java.math.BigDecimal;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
@Data
@ApiModel(description = "总车流及金额信息数据")
public class CarFlowResultDto {

	@ApiModelProperty("当日总车流量")
	private BigDecimal dayPassFlow;
	
	@ApiModelProperty("当日服务区总车流量")
	private BigDecimal dayServFlow;
	
	@ApiModelProperty("当前总车流量")
	private BigDecimal curPassFlow;
	
	@ApiModelProperty("当前服务区总车流量")
	private BigDecimal curServFlow;
	
	@ApiModelProperty("当日收费参考金额(元)格式化数据")
	private String totalFee;
	
	@ApiModelProperty("当日异常车辆")
	private AbNormalCarDto carDto;

	@ApiModelProperty("服务区服务能力")
	private BigDecimal serviceFlowCapacity;
}
