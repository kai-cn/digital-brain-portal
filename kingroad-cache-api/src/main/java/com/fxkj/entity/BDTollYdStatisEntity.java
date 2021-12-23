package com.fxkj.entity;

import java.math.BigDecimal;
import java.util.Date;

import lombok.Data;
/**
 * 收费站拥堵统计信息
 * @author Qiuchen
 * @date 2021年12月17日
 */
@Data
public class BDTollYdStatisEntity {

	// 收费站id
	private String tollCode;
	
	//收费站对应的百度groupId
	private String groupId;
	
	//收费站名称
	private String tollName;
	
	//拥堵开始时间
	private Date startTime;
	
	//拥堵结束时间
	private Date endTime;
	
	//本次拥堵最长长度(单位: 分)
	private BigDecimal congestLength;
	
	//本次拥堵总共时长(单位: 千米)
	private BigDecimal closeDuration;

	private String start;

	private String end;
}
