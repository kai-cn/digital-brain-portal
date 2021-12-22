package com.kingroad.brainui.web.lane.dto;

import javax.validation.constraints.NotEmpty;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
@Data
@ApiModel(description = "收费站查询数据")
public class TollCodeQueryDto {

	@NotEmpty
	@ApiModelProperty(value = "收费站编码", required = true)
	private String tollCode;
}
