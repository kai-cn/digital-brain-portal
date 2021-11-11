package com.kingroad.brainui.web.crosscache.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
@Data
@ApiModel(description = "点信息")
public class PointDto {

	public PointDto() {
	}

	public PointDto(String longitude, String latitude) {
		this.longitude = longitude;
		this.latitude = latitude;
	}

	@ApiModelProperty("经度")
	private String longitude;

	@ApiModelProperty("纬度")
	private String latitude;
}
