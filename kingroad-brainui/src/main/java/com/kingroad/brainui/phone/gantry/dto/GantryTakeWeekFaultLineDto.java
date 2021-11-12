package com.kingroad.brainui.phone.gantry.dto;

import java.math.BigDecimal;
import java.util.List;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "一周故障折线dto")
public class GantryTakeWeekFaultLineDto {

	@ApiModelProperty("日期")
	private List<String> date;
	
	@ApiModelProperty("故障数量")
	private List<BigDecimal> faultNum;
	
	@ApiModelProperty("故障时长")
	private List<BigDecimal> faultTime;
}
