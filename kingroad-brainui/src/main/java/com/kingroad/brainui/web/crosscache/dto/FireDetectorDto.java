package com.kingroad.brainui.web.crosscache.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "火灾报警器数据")
public class FireDetectorDto {

	@ApiModelProperty("告警个数")
	private String alarmNum;
	
	@ApiModelProperty("报警器总数")
	private String count;
}
