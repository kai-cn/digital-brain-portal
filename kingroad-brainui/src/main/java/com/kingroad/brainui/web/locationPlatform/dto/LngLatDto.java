package com.kingroad.brainui.web.locationPlatform.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "经纬度信息")
public class LngLatDto {

	@ApiModelProperty("经度")
	private String lng84;

	@ApiModelProperty("纬度")
	private String lat84;

	@ApiModelProperty("更新时间")
	private String uploadTime;

}
