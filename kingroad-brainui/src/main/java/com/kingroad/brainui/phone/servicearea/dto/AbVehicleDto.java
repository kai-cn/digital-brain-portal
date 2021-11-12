package com.kingroad.brainui.phone.servicearea.dto;

import java.util.List;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
@Data
@ApiModel(description = "两客一危数据dto")
public class AbVehicleDto {

	@ApiModelProperty("车总数量")
	private int total;
	
	@ApiModelProperty("包车客运车数量")
	private int passengeraCount;
	
	@ApiModelProperty("班车客运车数量")
	private int passengerbCount;
	
	@ApiModelProperty("危险品货运车数量")
	private int passengercCount;
	
	@ApiModelProperty("服务区数量")
	private int areaCount;
	
	@ApiModelProperty("停放车服务区数量")
	private int useAreaCount;
	
	@ApiModelProperty("停放服务区信息")
	private List<ServiceCarDto> dtos;
}
