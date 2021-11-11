package com.kingroad.brainui.web.crosscache.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "卡口类型结果数据")
public class CrossFlagResultDto {

	@ApiModelProperty("卡口类型值")
	private String type;
	
	@ApiModelProperty("卡口类型名")
	private String name;
}
