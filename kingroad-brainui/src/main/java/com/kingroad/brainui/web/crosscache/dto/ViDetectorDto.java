package com.kingroad.brainui.web.crosscache.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
@Data
@ApiModel(description = "vi检测仪数据")
public class ViDetectorDto {

	@ApiModelProperty("告警设备数量")
	private String alarmNum;
	
	@ApiModelProperty("设备总数")
	private String count;
	
	@ApiModelProperty("最低能见度")
	private String minVisibility;
	
	@ApiModelProperty("是否正常[1: 正常, 0: 异常]")
	private String isNormal;
}
