package com.kingroad.brainui.web.video.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotEmpty;

@Data
@ApiModel(description = "云视频数据查询信息")
public class VideoCloudDataQueryDto {
	@NotEmpty
	@ApiModelProperty(value = "设施id", required = true)
	private String id;

	@NotEmpty
	@ApiModelProperty(value = "视频类型", required = true)
	private String type;
}
