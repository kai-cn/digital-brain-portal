package com.kingroad.brainui.web.carflow.dto;

import javax.validation.constraints.NotEmpty;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
@Data
@ApiModel("车流量查询")
public class CarFlowQueryDto {

	@NotEmpty
	@ApiModelProperty(value = "车流量类型[1:入口, 2:出口]", required = true)
	private String flowType;
}
