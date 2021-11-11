package com.kingroad.brainui.web.flow.dto;

import java.math.BigDecimal;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
@Data
@ApiModel(description = "流量排行信息")
public class FlowRankInfoDto {

	@ApiModelProperty("名称")
	private String name;
	
	@ApiModelProperty("排序")
	private int sort;
	
	@ApiModelProperty("流量")
	private BigDecimal flowCount;
	
	@ApiModelProperty("收费站编码 / 服务区编码 / 断面编码")
	private String code;
}
