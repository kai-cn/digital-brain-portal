package com.kingroad.brainui.web.crosscache.dto;

import javax.validation.constraints.NotEmpty;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "卡口类型查询信息")
public class CrossTypeQueryDto {
	@NotEmpty
	@ApiModelProperty(value = "卡口类型[1:卡口, 2:收费站, 3:服务区]", required = true)
	private String type;
}
