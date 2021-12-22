package com.kingroad.brainui.web.tollDynamic.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Collections;
import java.util.List;

@Data
@ApiModel(description = "动环检测-监控设备数据")
@EqualsAndHashCode(callSuper = false)
public class DeviceMonitorDataDto extends TollDynamicDataDto{

	@ApiModelProperty("内存占用率")
	private String ram;

	@ApiModelProperty("内存占用率单位")
	private String ramUnit;

	@ApiModelProperty("CPU使用率")
	private String cpu;

	@ApiModelProperty("CPU使用率单位")
	private String cpuUnit;

	@ApiModelProperty("弹窗数据")
	List<DeviceDetaiDataDto> data = Collections.emptyList();

}
