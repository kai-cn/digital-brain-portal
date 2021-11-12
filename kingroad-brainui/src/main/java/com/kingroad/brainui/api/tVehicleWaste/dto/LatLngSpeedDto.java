package com.kingroad.brainui.api.tVehicleWaste.dto;

import java.util.List;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
@Data
@ApiModel(description = "经纬度超速信息")
public class LatLngSpeedDto {

	@ApiModelProperty("是否超速[0:否, 1:是]")
	private String speeding;
	
	@ApiModelProperty("经纬度信息")
	List<LatLngDto> latLngDtoList;
}
