package com.kingroad.brainui.web.tollcache.dto;

import javax.validation.constraints.NotEmpty;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "收费站查询信息")
public class TollInfoQueryDto {
	@NotEmpty
	@ApiModelProperty(value = "收费站编码", required = true)
	private String code;
}
