package com.kingroad.brainui.api.tVehicleWaste.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
@Data
@ApiModel(description = "经纬度信息")
public class LatLngDto {

	@ApiModelProperty("纬度")
	private String latitude;
	
	@ApiModelProperty("经度")
	private String longitude;
}
