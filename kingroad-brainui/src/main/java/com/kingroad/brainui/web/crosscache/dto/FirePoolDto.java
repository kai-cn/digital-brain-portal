package com.kingroad.brainui.web.crosscache.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
@Data
@ApiModel(description = "消防水池数据")
public class FirePoolDto {

	@ApiModelProperty("正常个数")
	private String normalNum;
	
	@ApiModelProperty("最低水位")
	private String minLen;
	
	@ApiModelProperty("是否正常[1: 正常, 0: 异常]")
	private String isNormal;
}
