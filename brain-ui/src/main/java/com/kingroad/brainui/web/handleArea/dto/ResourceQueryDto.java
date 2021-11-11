package com.kingroad.brainui.web.handleArea.dto;

import javax.validation.constraints.NotNull;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "摄像头资源查询对象")
public class ResourceQueryDto {

	@NotNull
	@ApiModelProperty("摄像头code信息")
	private String pIndexCode;
}
