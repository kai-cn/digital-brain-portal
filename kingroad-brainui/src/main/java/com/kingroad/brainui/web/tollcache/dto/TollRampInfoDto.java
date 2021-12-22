package com.kingroad.brainui.web.tollcache.dto;

import java.math.BigDecimal;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "收费站拥堵详情")
public class TollRampInfoDto {

	@ApiModelProperty("收费站编码")
	private String code;
	
	@ApiModelProperty("拥堵持续时长,单位:分钟")
	private BigDecimal congestDurationMin;
	
	@ApiModelProperty("方向[0:主线, 1:出口, 2:入口]")
	private String inOutType;
	
	@ApiModelProperty("拥堵长度,单位:M")
	private BigDecimal congestLength;
	
	@ApiModelProperty("收费站拥堵状态[0:正常, 1:缓行, 2:拥堵]")
	private String status;
	
	@ApiModelProperty("所属机构名称")
	private String orgName;
}
