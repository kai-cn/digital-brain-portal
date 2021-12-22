package com.kingroad.brainui.web.tollDynamic.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Collections;
import java.util.List;

@Data
@ApiModel(description = "动环检测-门禁状态数据")
@EqualsAndHashCode(callSuper = false)
public class AccessControlDataDto extends TollDynamicDataDto {

	@ApiModelProperty("门禁状态[0:关闭; 1:开启]")
	private String accessControlStatus;

	@ApiModelProperty("弹窗数据")
	List<DeviceDetaiDataDto> data = Collections.emptyList();
}
