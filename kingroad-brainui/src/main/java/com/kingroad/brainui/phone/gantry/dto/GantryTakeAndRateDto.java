package com.kingroad.brainui.phone.gantry.dto;

import java.util.List;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
@Data
@ApiModel(description = "门架抓拍/一周抓拍折线/管理中心误差/门架误差dto")
public class GantryTakeAndRateDto {

	@ApiModelProperty("当日门架抓拍 / 近一周流水抓拍误差dto")
	private GantryDayTakeDto dayTake;
	
	@ApiModelProperty("一周抓拍折线dto")
	private GantryWeekTakeLineDto weekTakeLine;
	
	@ApiModelProperty("管理中心误差率")
	private List<GantryOrgRateDto> orgRate;
	
	@ApiModelProperty("门架误差率")
	private List<GantryRateDto> gantryRate;
}
