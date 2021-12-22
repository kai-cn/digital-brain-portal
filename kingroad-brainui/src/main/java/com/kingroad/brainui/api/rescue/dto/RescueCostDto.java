package com.kingroad.brainui.api.rescue.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
@Data
@ApiModel(description = "工单费用详情")
public class RescueCostDto {
	
	@ApiModelProperty("是否计算金额[0:未计算, 1:已计算]")
	private Integer isbulu;

	@ApiModelProperty("应收金额")
	private String paytotal;
	
	@ApiModelProperty("支付状态[118000:待支付, 118010:已支付, 118020:已退款]")
	private String paystatus;
	
	@ApiModelProperty(" 被救援车 ID")
	private String berescuedid;
	
	@ApiModelProperty("拖车里程")
	private String tuomiles;
	
	@ApiModelProperty("拖车费用")
	private String tuomoney;
	
	@ApiModelProperty("拖车类型")
	private String tuotyperemark;
	
	@ApiModelProperty("吊车吨位")
	private String diaoton;
	
	@ApiModelProperty("吊车费用")
	private String diaomoney;
	
	@ApiModelProperty("吊车类型")
	private String diaoremark;
	
	@ApiModelProperty("搬运吨位")
	private String byton;
	
	@ApiModelProperty("搬运费用")
	private String bymoney;
	
	@ApiModelProperty("租赁里程")
	private String rentmiles;
	
	@ApiModelProperty("租赁费用")
	private String rentmoney;
	
	@ApiModelProperty("拆装轮胎费用")
	private String qiangmoney1;
	
	@ApiModelProperty("拆补轮胎只数")
	private String qiangltcount;
	
	@ApiModelProperty("切割车体费用")
	private String qiangqgmoney;
	
	@ApiModelProperty("切割车体车次")
	private String qiangqgcount;
	
	@ApiModelProperty("是否夜间抢修")
	private String isnightwork;
	
	@ApiModelProperty("抢修协商费用")
	private String qiangxsmoney;
	
	@ApiModelProperty("抢修说明")
	private String qiangremark;
	
	@ApiModelProperty("协商费用")
	private String bulu_consult_money;
	
	@ApiModelProperty("存场费用")
	private String cc_consult_money;
}
