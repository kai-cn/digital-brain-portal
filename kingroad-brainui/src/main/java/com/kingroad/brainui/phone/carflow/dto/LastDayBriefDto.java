package com.kingroad.brainui.phone.carflow.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "车流量-昨日简报数据")
public class LastDayBriefDto {

	@ApiModelProperty("总车流量")
	private Long total;

	@ApiModelProperty("入口车流量")
	private Long in;

	@ApiModelProperty("出口车流量")
	private Long out;

	@ApiModelProperty("较上日增长率(%)")
	private String growthRate;

	@ApiModelProperty("较上日增长车流量")
	private Long growth;

	@ApiModelProperty("较上月日均增长率(%)")
	private String lastMonGrate;

	@ApiModelProperty("前两高峰出现时间")
	private String topTwo;

}
