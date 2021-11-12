package com.kingroad.brainui.phone.gantry.dto;

import java.util.List;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "门架抓拍设备故障dto")
public class GantryTakeFaultDto {

	@ApiModelProperty("设备故障情况")
	private GantryTakeDeviceDto device;
	@ApiModelProperty("一周故障折线")
	private GantryTakeWeekFaultLineDto weekLine;
	@ApiModelProperty("管理中心故障数")
	private List<GantryOrgFaultDto> orgFault;
	@ApiModelProperty("门架故障时长")
	private List<GantryFaultTimeDto> faultTime;
}