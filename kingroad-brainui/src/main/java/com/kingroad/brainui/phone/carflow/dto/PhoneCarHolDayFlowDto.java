package com.kingroad.brainui.phone.carflow.dto;

import java.math.BigDecimal;
import java.util.List;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
@Data
@ApiModel(description = "节日车流dto")
public class PhoneCarHolDayFlowDto {

	@ApiModelProperty("节假日名称")
	private String name;
	
	@ApiModelProperty("总车流")
	private BigDecimal total;
	
	@ApiModelProperty("入口总车流")
	private BigDecimal in;
	
	@ApiModelProperty("出口总车流")
	private BigDecimal out;
	
	@ApiModelProperty("较去年增长率(单位: %)")
	private BigDecimal growthRate;
	
	@ApiModelProperty("较去年增长数")
	private BigDecimal growth;
	
	@ApiModelProperty("排序")
	private int sort;
	
	@ApiModelProperty("节假日车流详情")
	private List<PhoneCarDayFlowInfoDto> infos;
}
