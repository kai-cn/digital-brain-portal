package com.kingroad.brainui.web.flow.dto;

import java.math.BigDecimal;
import java.util.List;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
@Data
@ApiModel(description = "流量排行弹框信息")
public class FlowRankDto {

	@ApiModelProperty("流量类型[1:收费站, 2:断面, 3:服务区]")
	private String flowType;
	
	@ApiModelProperty("收费站入口流量 / 服务区上行流量 / 断面流量")
	private List<FlowRankInfoDto> inFlow;
	
	@ApiModelProperty("收费站出口流量 / 服务区下行流量")
	private List<FlowRankInfoDto> outFlow;
	
	@ApiModelProperty("最大入口 / 上行 / 断面流量值")
	private BigDecimal maxInFlowCount;
	
	@ApiModelProperty("最大出口 / 下行流量值")
	private BigDecimal maxOutFlowCount;
}
