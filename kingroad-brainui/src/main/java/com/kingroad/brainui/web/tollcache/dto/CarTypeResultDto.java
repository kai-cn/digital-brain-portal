package com.kingroad.brainui.web.tollcache.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "车类型信息")
public class CarTypeResultDto {

	@ApiModelProperty("类型[1:客车, 2:货车, 3:作业车]")
	private String type;
	
	@ApiModelProperty("名称")
	private String name;
}
