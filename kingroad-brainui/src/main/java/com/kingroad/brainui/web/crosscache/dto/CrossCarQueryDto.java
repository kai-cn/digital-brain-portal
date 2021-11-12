package com.kingroad.brainui.web.crosscache.dto;

import javax.validation.constraints.NotEmpty;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "车辆查询信息")
public class CrossCarQueryDto {

	@NotEmpty
	@ApiModelProperty(value = "车牌号", required = true)
	private String code;
	
	@NotEmpty
	@ApiModelProperty(value = "车牌颜色编码", required = true)
	private String colorCode;
}
