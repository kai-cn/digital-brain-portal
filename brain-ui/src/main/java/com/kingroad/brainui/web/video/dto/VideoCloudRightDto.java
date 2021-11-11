package com.kingroad.brainui.web.video.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "视频右侧栏目信息")
public class VideoCloudRightDto {

	@ApiModelProperty("右侧栏目id")
	private Integer id;

	@ApiModelProperty("右侧栏目名称")
	private String name;

	@ApiModelProperty("顶部栏目id")
	private Integer topId;

}
