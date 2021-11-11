package com.kingroad.brainui.web.tollcache.dto;

import java.math.BigDecimal;
import java.util.List;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "车名-车型数据")
public class CarDataDto {
	
	@ApiModelProperty("车名集")
	private List<String> carName;
	
	@ApiModelProperty("出口车型数据集")
	private List<BigDecimal> outSeries;
	
	@ApiModelProperty("出口车型数据集")
	private List<BigDecimal> inSeries;
}
