package com.kingroad.brainui.web.alarm.dto;

import javax.validation.constraints.NotNull;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "交通类型查询")
public class ConQueryDto {

	@NotNull
	@ApiModelProperty("筛选类型集")
	private int[] types;
}
