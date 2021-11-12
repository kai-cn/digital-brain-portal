package com.kingroad.brainui.web.video.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "云视频详情信息")
public class VideoCloudDetailDto {
	
	@ApiModelProperty("视频ID")
	private String deviceId;

	@ApiModelProperty("视频名称")
	private String name;

	@ApiModelProperty("顶部栏目id")
	private Integer topId;

	@ApiModelProperty("右侧栏目id")
	private Integer rightId;

}
