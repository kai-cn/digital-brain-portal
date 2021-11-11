package com.kingroad.brainui.web.tollcache.dto;

import java.math.BigDecimal;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "收费站详情")
public class TollInfoDto {

	@ApiModelProperty("收费站名")
	private String tollageName;
	
	@ApiModelProperty("所属路段（管理中心）")
	private String sectionName;
	
	@ApiModelProperty("入口开启数量")
	private BigDecimal inLaneOpenNumber;
	
	@ApiModelProperty("入口关闭数量")
	private BigDecimal inLaneCloseNumber;
	
	@ApiModelProperty("出口开启数量")
	private BigDecimal outLaneOpenNumber;
	
	@ApiModelProperty("出口关闭数量")
	private BigDecimal outLaneCloseNumber;
	
	@ApiModelProperty("智能车道控制器总数量")
	private BigDecimal controlNum;
	
	@ApiModelProperty("收费站今日收费总金额格式化")
	private String tollTotalFeeFormat;
	
	@ApiModelProperty("今日入口车流量")
	private BigDecimal inCarFlow;
	
	@ApiModelProperty("今日出口车流量")
	private BigDecimal outCarFlow;
	
	@ApiModelProperty("etc车道数量")
	private int etc;
	
	@ApiModelProperty("混合车道数量")
	private int hybrid;
	
	@ApiModelProperty("mtc车道数量")
	private int mtc;
	
	@ApiModelProperty("今日入口车流量排名")
	private BigDecimal inCarFlowRank;
	
	@ApiModelProperty("今日出口车流量排名")
	private BigDecimal outCarFlowRank;
}
