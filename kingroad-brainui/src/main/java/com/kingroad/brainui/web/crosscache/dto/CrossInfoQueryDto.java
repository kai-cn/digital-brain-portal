package com.kingroad.brainui.web.crosscache.dto;

import javax.validation.constraints.NotEmpty;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "卡口查询")
public class CrossInfoQueryDto {

	@NotEmpty
	@ApiModelProperty("类型[1:门架, 3:服务区, 5: 隧道], 默认:门架")
	private String type;
	
	@NotEmpty
	@ApiModelProperty("编码")
	private String code;
}
