package com.kingroad.brainui.web.crosscache.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "经纬度信息")
public class LngLatDto {

	public LngLatDto() {
	}

	public LngLatDto(String longitude, String latitude) {
		this.longitude = longitude;
		this.latitude = latitude;
	}

	@ApiModelProperty("经度")
	private String longitude;

	@ApiModelProperty("纬度")
	private String latitude;
}
