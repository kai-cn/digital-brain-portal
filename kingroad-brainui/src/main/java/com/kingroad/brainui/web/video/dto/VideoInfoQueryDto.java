package com.kingroad.brainui.web.video.dto;

import javax.validation.constraints.NotEmpty;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "视频详情查询")
public class VideoInfoQueryDto {

	@NotEmpty
	@ApiModelProperty(value = "视频设备唯一标识符", required = true)
	private String deviceId;
	
	@ApiModelProperty("视频清晰度[0:高清, 1:标清], 默认:1")
	private Integer streamType;
}
