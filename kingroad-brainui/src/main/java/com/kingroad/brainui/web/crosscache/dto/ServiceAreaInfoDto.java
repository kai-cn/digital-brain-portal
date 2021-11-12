package com.kingroad.brainui.web.crosscache.dto;

import java.math.BigDecimal;
import java.util.List;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
@Data
@ApiModel(description = "服务区上下行信息")
public class ServiceAreaInfoDto {
	
	@ApiModelProperty("服务区上下行类型[1: 上行, 2: 下行]")
	private String type;
	
	@ApiModelProperty("唯一编码")
	private String code;
	
	@ApiModelProperty("服务区上下行名称")
	private String name;
	
	@ApiModelProperty("当日车流量")
	private BigDecimal dayFlow;
	
	@ApiModelProperty("当日车流排名")
	private int daySort;
	
	@ApiModelProperty("当前车流量")
	private BigDecimal nowFlow;
	
	@ApiModelProperty("当前车流排名")
	private int nowSort;
	
	@ApiModelProperty("服务区入口流量")
	private BigDecimal inFlow;
	
	@ApiModelProperty("服务区入口排名")
	private int inSort;
	
	@ApiModelProperty("服务区出口排名")
	private BigDecimal outFlow;
	
	@ApiModelProperty("服务区出口排名")
	private int outSort;
	
	@ApiModelProperty("服务区两客一危车辆数量")
	private BigDecimal lyCarNum;
	
	@ApiModelProperty("服务区当日营收")
	private BigDecimal dayMoney;
	
	@ApiModelProperty("服务区当日营收字符类型(单位:元)")
	private String dayMoneyStr;
	
	@ApiModelProperty("列表_服务区充能信息列表(油 / 电桩信息)")
	private List<ServiceChargingProwerDto> chargingProwers;
	
	@ApiModelProperty("列表_服务区厕所信息列表")
	private List<ServiceToiletDto> toilets;
}
