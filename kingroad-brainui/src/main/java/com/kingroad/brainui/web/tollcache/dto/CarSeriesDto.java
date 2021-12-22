package com.kingroad.brainui.web.tollcache.dto;

import java.math.BigDecimal;
import java.util.List;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "车型数据")
public class CarSeriesDto {

	@ApiModelProperty("出入口类型[0:入口, 1:出口]")
	private String laneType;
	
	@ApiModelProperty("车型[1:客车, 2:货车, 3:作业车]")
	private String type;
	
	@ApiModelProperty("统计数据集")
	private List<BigDecimal> data;
	
}
