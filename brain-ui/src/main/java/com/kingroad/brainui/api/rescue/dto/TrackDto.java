package com.kingroad.brainui.api.rescue.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "救援信息轨迹")
public class TrackDto {

	@ApiModelProperty("救援轨迹名称")
	private String trackname;
	
	@ApiModelProperty("救援轨迹时间")
	private String uploadtime;
	
	@ApiModelProperty("纬度")
	private String latitude;
	
	@ApiModelProperty("经度")
	private String longitude;
}
