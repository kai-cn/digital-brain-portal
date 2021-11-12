package com.kingroad.brainui.web.crosscache.dto;

import java.math.BigDecimal;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("服务区充能信息")
public class ServiceChargingProwerDto {

	@ApiModelProperty("类型[1: 油, 2: 电]")
	private String type;
	
	@ApiModelProperty("名称")
	private String name;
	
	@ApiModelProperty("数量(类型为1油时,单位:升; 电时,单位:空闲个数)")
	private BigDecimal num;
	
	@ApiModelProperty("排序")
	private int sort;
}
