package com.kingroad.brainui.web.video.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "收费站视频信息")
public class VideoResultDto {

	@ApiModelProperty("视频地址")
	private String videoUrl;
	@ApiModelProperty("摄像头编码")
	private String videoCode;
	@ApiModelProperty("收费站编码")
	private String tollCode;
	@ApiModelProperty("清晰度类型[0:高清, 1:标清]")
	private Integer streamType;
}
