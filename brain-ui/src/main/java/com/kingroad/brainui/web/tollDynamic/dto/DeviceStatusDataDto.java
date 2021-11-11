package com.kingroad.brainui.web.tollDynamic.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Collections;
import java.util.List;

@Data
@ApiModel(description = "动环检测-设备状态数据")
@EqualsAndHashCode(callSuper = false)
public class DeviceStatusDataDto extends TollDynamicDataDto {

	@ApiModelProperty("采集量")
	private String signalValue;

	@ApiModelProperty("采集量单位")
	private String unit;

	@ApiModelProperty("弹窗数据")
	List<DeviceDetaiDataDto> data = Collections.emptyList();
}
