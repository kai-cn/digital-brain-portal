package com.kingroad.brainui.web.option.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "选项栏统计信息")
public class OptionStaticResultDto {

	@ApiModelProperty("收费站关闭数量")
	private Integer closeTollCount;
	
	@ApiModelProperty("车道封闭数量")
	private Integer closeLaneCount;
	
	@ApiModelProperty("事故救援数量")
	private Integer helpCount;
	
	@ApiModelProperty("施工作业数量")
	private Integer consCount;
	
	@ApiModelProperty("排障作业数量")
	private Integer hitchCount;
	
	@ApiModelProperty("拥堵收费站数量")
	private Integer rampCount;
	
	@ApiModelProperty("排障作业-事故救援总数量")
	private Integer hitchHelpCount;
	
	@ApiModelProperty("服务区数量")
	private Integer serverCount;
	
	@ApiModelProperty("两客一危数量")
	private Integer lyCount;
	
	@ApiModelProperty("隧道数量")
	private Integer tunnelCount;
	
	@ApiModelProperty("预警隧道数量")
	private Integer alarmTunnelCount;
	
}
