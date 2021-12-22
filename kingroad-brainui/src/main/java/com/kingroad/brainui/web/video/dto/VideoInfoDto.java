package com.kingroad.brainui.web.video.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "摄像头视频流信息详情")
public class VideoInfoDto {

	@ApiModelProperty("视频清晰度[0:高清, 1:标清], 默认:1")
	private Integer streamType;
	
	@ApiModelProperty("视频流地址")
	private String url;
	
	@ApiModelProperty("视频设备唯一标识符")
	private String deviceId;
	
	@ApiModelProperty("视频图片地址")
	private String picUrl;
}
