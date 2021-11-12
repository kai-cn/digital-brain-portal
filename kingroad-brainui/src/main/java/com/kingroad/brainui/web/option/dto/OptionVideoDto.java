package com.kingroad.brainui.web.option.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "云视频选项栏数据")
public class OptionVideoDto {

	@ApiModelProperty("视频类型")
	private String key;

	@ApiModelProperty("视频类型名称")
	private String title;
	
}
