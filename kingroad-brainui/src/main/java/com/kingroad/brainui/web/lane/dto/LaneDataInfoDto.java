package com.kingroad.brainui.web.lane.dto;

import java.math.BigDecimal;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "车道信息")
public class LaneDataInfoDto {

	@ApiModelProperty("车道编号")
	private String laneCode;
	
	@ApiModelProperty("车道名称")
	private String laneName;
	
	@ApiModelProperty("车道类型名称")
	private String laneType;
	
	@ApiModelProperty("车道状态[0:车道开启, 1:车道封闭]")
	private String laneStatus;
	
	@ApiModelProperty("车道流量")
	private BigDecimal flow;
	
	@ApiModelProperty("车道类型[1:ETC, 2:混合, 3:MTC]")
	private String type;
	
	@ApiModelProperty("排序")
	private String sort;
}
