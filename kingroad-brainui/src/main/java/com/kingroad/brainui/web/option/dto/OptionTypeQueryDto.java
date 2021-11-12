package com.kingroad.brainui.web.option.dto;

import javax.validation.constraints.NotEmpty;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "选项栏查询信息")
public class OptionTypeQueryDto {

	@NotEmpty
	@ApiModelProperty(value = "选项栏类型[1:救援栏, 2:施工栏, 3:排障栏]", required = true)
	private String optionType;
}
