package com.kingroad.brainui.web.tollDynamic.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Collections;
import java.util.List;

@Data
@ApiModel(description = "动环检测-空调数据")
public class AirConditionerDataDto {

	@ApiModelProperty("温度")
	private String temperature;

	@ApiModelProperty("温度单位")
	private String temperatureUnit;

	@ApiModelProperty("风量")
	private String airVolume;

	@ApiModelProperty("风量单位")
	private String airVolumeUnit;

	@ApiModelProperty("告警等级名称")
	private String alarmLevelName;

	@ApiModelProperty("弹窗数据")
	List<DeviceDetaiDataDto> data = Collections.emptyList();

}
