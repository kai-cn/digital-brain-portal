package com.kingroad.brainui.web.crosscache.dto;

import java.math.BigDecimal;
import java.util.List;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
@Data
@ApiModel(description = "路线信息")
public class LineInfoDto {
	
	@ApiModelProperty("是否超速[0:否, 1:是]")
	private String isSpeeding;
	
	@ApiModelProperty("该路段平均速度(km/h)")
	private BigDecimal aveSpeed;
	
	@ApiModelProperty("距离(km)")
	private BigDecimal distance;
	
	@ApiModelProperty("经纬度信息集合")
	private List<LngLatDto> points;
}
