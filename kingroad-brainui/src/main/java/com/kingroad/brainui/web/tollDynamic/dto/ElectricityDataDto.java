package com.kingroad.brainui.web.tollDynamic.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Collections;
import java.util.List;

@Data
@ApiModel(description = "动环检测-雅达电表数据")
public class ElectricityDataDto {

	@ApiModelProperty("告警等级名称")
	private String alarmLevelName;

	@ApiModelProperty("弹窗数据")
	List<DeviceDetaiDataDto> data = Collections.emptyList();

}
