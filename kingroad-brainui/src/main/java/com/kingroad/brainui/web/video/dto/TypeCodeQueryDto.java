package com.kingroad.brainui.web.video.dto;

import javax.validation.constraints.NotEmpty;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "类型编码查询信息")
public class TypeCodeQueryDto {

	@NotEmpty
	@ApiModelProperty(value = "类型[201:救援类型, 202:排障类型, 203:清障救援类型, 3:高德拥堵类型, 5:交通类型]", required = true)
	private String category;
	
	@NotEmpty
	@ApiModelProperty(value = "编码", required = true)
	private String code;
}
