package com.kingroad.brainui.web.flow.dto;

import java.math.BigDecimal;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "流量信息")
public class FlowInfoDto {

	@ApiModelProperty("流量类型[1:收费站, 2:断面, 3:服务区]")
	private String flowType;

	@ApiModelProperty("编号")
	private String code;

	@ApiModelProperty("名称")
	private String name;
	
	@ApiModelProperty("流量")
	private BigDecimal flowCount;
}
