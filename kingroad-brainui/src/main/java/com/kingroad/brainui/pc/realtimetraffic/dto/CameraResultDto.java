package com.kingroad.brainui.pc.realtimetraffic.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "批量摄像头查询结果数据")
public class CameraResultDto {
	
	@ApiModelProperty("设备ID")
	private String deviceId;
	
	@ApiModelProperty("设备名称")
	private String name;
	
	@ApiModelProperty("设备经度")
	private String longitude;

	@ApiModelProperty("设备纬度")
	private String latitude;

}
