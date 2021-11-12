package com.kingroad.brainui.web.carflow.dto;

import java.util.List;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
@Data
@ApiModel(description = "车流量信息")
public class CarFlowTrendDto {
	
	@ApiModelProperty("流量类型[1:入口, 2:出口]")
	private String flowType;

	@ApiModelProperty("车流量集")
	private List<FlowDataInfoDto> flow;
	
	@ApiModelProperty("时间集")
	private List<String> time;
}