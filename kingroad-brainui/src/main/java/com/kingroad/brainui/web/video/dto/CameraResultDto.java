package com.kingroad.brainui.web.video.dto;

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

	@ApiModelProperty("监控资源类型[0:枪机,1:半球,2:快球,3:带云机]")
	private String cameraType;

	@ApiModelProperty("监控资源状态[0:离线,1:在线]")
	private String status;

	@ApiModelProperty("最近播放资源状态[0:否,1:是]")
	private String isTrue;

}
