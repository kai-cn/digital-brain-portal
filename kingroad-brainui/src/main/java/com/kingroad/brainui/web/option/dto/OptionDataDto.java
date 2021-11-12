package com.kingroad.brainui.web.option.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "选项栏业务数据")
public class OptionDataDto {

	@ApiModelProperty("编码")
	private String code;
	
	@ApiModelProperty("类型[1:救援栏, 2:施工栏, 3:排障栏]")
	private String optionType;
	
	@ApiModelProperty("经度")
	private String longitude;
	
	@ApiModelProperty("纬度")
	private String latitude;
	
	@ApiModelProperty("救援工单id")
	private String detailId;
	
}
