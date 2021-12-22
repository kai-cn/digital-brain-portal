package com.kingroad.brainui.web.option.dto;

import javax.validation.constraints.NotEmpty;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("救援 / 排障 订单查询")
public class OrderQueryDto {

	@NotEmpty
	@ApiModelProperty("选项栏类型[1:救援, 3:排障]")
	private String optionType;
	
	@NotEmpty
	@ApiModelProperty("订单编号")
	private String code;
	
}
