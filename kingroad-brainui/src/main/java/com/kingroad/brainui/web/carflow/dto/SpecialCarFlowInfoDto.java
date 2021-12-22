package com.kingroad.brainui.web.carflow.dto;

import java.math.BigDecimal;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "重点车流量信息")
public class SpecialCarFlowInfoDto {

	@ApiModelProperty("当日车流量")
	private BigDecimal dayPassFlow;
	
	@ApiModelProperty("当日服务区车流量")
	private BigDecimal dayServFlow;
	
	@ApiModelProperty("当前车流量")
	private BigDecimal curPassFlow;
	
	@ApiModelProperty("当前服务区车流量")
	private BigDecimal curServFlow;
	
}
