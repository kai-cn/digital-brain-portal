package com.fxkj.entity;

import java.math.BigDecimal;

import lombok.Data;
/**
 * 收费站收费业务
 * @author Qiuchen
 * 2021年12月17日
 */
@Data
public class TollFeeEntity {

	//昨日收费站收费总额
	private BigDecimal yesterdayFee;
	
	//昨日收费站排名第一的收费站名称
	private String tollTop1;
	
	//昨日收费站排名第一的收费金额
	private BigDecimal tollTop1Fee;
	
	//昨日路段收费排名第一的路段名称
	private String sectionTop1;
	
	//昨日路段排名第一的收费金额
	private BigDecimal sectionTop1Fee;
	
	//昨日Etc收费总金额
	private BigDecimal etcFee;
	
	//昨日其他收费金额
	private BigDecimal otherFee;
	
	//昨日：前日总收费涨跌 单位:%
	private BigDecimal upOrDown;
}
