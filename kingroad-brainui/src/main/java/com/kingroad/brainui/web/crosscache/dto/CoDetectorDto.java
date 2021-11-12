package com.kingroad.brainui.web.crosscache.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "co检测仪数据")
public class CoDetectorDto {

	@ApiModelProperty("设备正常个数")
	private String normalNum;
	
	@ApiModelProperty("最高检测数值")
	private String max;
	
	@ApiModelProperty("是否正常[1: 正常, 0: 异常]")
	private String isNoraml;
}
