package com.kingroad.brainui.web.brainFlowRank.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author jiaokunpeng
 * @date 2021-10-21
 */
@Data
@ApiModel(description = "流量占比返回参数")
public class ResultRatioDto {

	@ApiModelProperty("客车流量占比")
	private String carFlowRatio;

	@ApiModelProperty("客车流量")
	private String carFlow;

	@ApiModelProperty("客车流量第一")
	private String carFlowMax;

	@ApiModelProperty("货车流量占比")
	private String truckFlowRatio;

	@ApiModelProperty("货车流量")
	private String truckFlow;

	@ApiModelProperty("货车流量第一")
	private String truckFlowMax;

	@ApiModelProperty("总流量")
	private String flow;

	@ApiModelProperty("总流量第一")
	private String flowMax;
}
