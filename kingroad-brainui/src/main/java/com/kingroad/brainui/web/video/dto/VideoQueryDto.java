package com.kingroad.brainui.web.video.dto;

import javax.validation.constraints.NotEmpty;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
@Data
@ApiModel(description = "视频查询信息")
public class VideoQueryDto {
	@NotEmpty
	@ApiModelProperty(value = "收费站编码", required = true)
	private String code;
	
	@ApiModelProperty("位置[1:左视频, 2:右视频], 默认:1")
	private Integer location;
	
	@ApiModelProperty("视频清晰度类型[0:高清, 1:标清], 默认:1")
	private Integer streamType;
}
