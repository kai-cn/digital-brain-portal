package com.kingroad.brainui.pc.realtimetraffic.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotEmpty;

@Data
@ApiModel(description = "实时路况类型查询信息")
public class RealTimeTrafficTypeQueryDto {

	@NotEmpty
	@ApiModelProperty(value = "路况类型[3:高德拥堵类型, 5:交通类型, 6:拥堵收费站类型]", required = true)
	private String trafficType;
}
