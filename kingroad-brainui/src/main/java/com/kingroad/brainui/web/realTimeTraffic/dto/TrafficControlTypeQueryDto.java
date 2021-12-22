package com.kingroad.brainui.web.realTimeTraffic.dto;

import javax.validation.constraints.NotNull;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "交通类型查询信息")
public class TrafficControlTypeQueryDto {

	@NotNull
	@ApiModelProperty("交通类型集")
	private String type;

	@ApiModelProperty("接入端")
	private String call;

	@ApiModelProperty("来源数据[1:高德,2:百度]")
	private String dataFrom;
}
