package com.kingroad.brainui.web.carflow.dto;

import java.util.List;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
@Data
@ApiModel(description = "Y轴流量值数据")
public class FlowDataInfoDto {

	@ApiModelProperty("流量值")
	private List<String> value;
}
