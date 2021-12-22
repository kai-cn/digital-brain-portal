package com.kingroad.brainui.web.crosscache.dto;

import javax.validation.constraints.NotEmpty;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "车牌查询信息")
public class CrossCarBaseQueryDto {

	@NotEmpty
	@ApiModelProperty(value = "车牌号全名", required = true)
	private String code;
}
