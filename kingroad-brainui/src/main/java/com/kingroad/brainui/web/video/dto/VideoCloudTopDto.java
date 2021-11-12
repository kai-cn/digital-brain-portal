package com.kingroad.brainui.web.video.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "视频顶部栏目信息")
public class VideoCloudTopDto {

	@ApiModelProperty("顶部栏目id")
	private Integer id;

	@ApiModelProperty("顶部栏目名称")
	private String name;
}
