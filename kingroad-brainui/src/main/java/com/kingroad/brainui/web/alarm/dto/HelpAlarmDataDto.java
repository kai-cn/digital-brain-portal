package com.kingroad.brainui.web.alarm.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "救援告警位置详情数据")
public class HelpAlarmDataDto {

	@ApiModelProperty("救援工单号")
	private String code;
	
	@ApiModelProperty("类型[1:救援栏, 2:施工栏, 3:排障栏]")
	private String optionType;
	
	@ApiModelProperty("经度")
	private String longitude;
	
	@ApiModelProperty("纬度")
	private String latitude;
}
