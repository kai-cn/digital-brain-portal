package com.kingroad.brainui.web.crosscache.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "卡口基础数据")
public class CrossBaseResultDto {

	@ApiModelProperty("卡口编码")
	private String code;
	
	@ApiModelProperty("卡口名称")
	private String name;
}
