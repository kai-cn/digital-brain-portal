package com.kingroad.brainui.web.tollcache.dto;

import javax.validation.constraints.NotEmpty;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("查询车型数据")
public class CarDataQueryDto {

	@NotEmpty
	@ApiModelProperty("收费站编码")
	private String code;
	
	@ApiModelProperty(value = "车型[1:客车, 2:货车, 3:小车]", required = true)
	private String carType;
}
