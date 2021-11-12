package com.kingroad.brainui.web.alarm.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "异常隐患信息")
public class BnormalLatentDto {

	@ApiModelProperty("有入无出车辆数")
	private String noOut;
	
	@ApiModelProperty("路径异常车辆数")
	private String pathAbnormal;
	
	@ApiModelProperty("疲劳驾驶车辆数")
	private String tried;
	
	@ApiModelProperty("车速过快车辆")
	private String speeding;
}
