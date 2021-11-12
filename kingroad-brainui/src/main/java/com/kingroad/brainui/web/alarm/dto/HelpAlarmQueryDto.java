package com.kingroad.brainui.web.alarm.dto;

import javax.validation.constraints.NotEmpty;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "救援告警查询数据")
public class HelpAlarmQueryDto {

	@NotEmpty
	@ApiModelProperty("救援告警工单号")
	private String code;
}
