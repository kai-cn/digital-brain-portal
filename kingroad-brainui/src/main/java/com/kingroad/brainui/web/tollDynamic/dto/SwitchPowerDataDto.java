package com.kingroad.brainui.web.tollDynamic.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Collections;
import java.util.List;

@Data
@ApiModel(description = "动环检测-开关电源数据")
public class SwitchPowerDataDto {

	@ApiModelProperty("电压")
	private String voltage;
	@ApiModelProperty("电压单位")
	private String voltageUnit;

	@ApiModelProperty("电流")
	private String	current ;
	@ApiModelProperty("电流单位")
	private String	currentUnit;

	@ApiModelProperty("告警等级名称")
	private String alarmLevelName;

	@ApiModelProperty("弹窗数据")
	List<DeviceDetaiDataDto> data = Collections.emptyList();

}
