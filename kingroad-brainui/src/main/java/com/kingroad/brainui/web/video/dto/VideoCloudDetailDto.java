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

	@ApiModelProperty("新增字段：监控资源类型[0:枪机,1:半球,2:快球,3:带云机]")
	private String cameraType = ((int) (Math.random()*4))+"";

	@ApiModelProperty("新增字段：监控资源状态[0:离线,1:在线]")
	private String status = ((int) (Math.random()*2))+"";

}
