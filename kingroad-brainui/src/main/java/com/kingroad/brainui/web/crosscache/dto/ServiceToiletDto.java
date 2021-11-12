package com.kingroad.brainui.web.crosscache.dto;

import java.math.BigDecimal;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "服务区厕所信息")
public class ServiceToiletDto {

	@ApiModelProperty("类型[0: 女厕, 1: 男厕]")
	private String type;
	
	@ApiModelProperty("名称")
	private String name;
	
	@ApiModelProperty("总个数")
	private BigDecimal count;
	
	@ApiModelProperty("空闲个数")
	private BigDecimal freeNum;
}
