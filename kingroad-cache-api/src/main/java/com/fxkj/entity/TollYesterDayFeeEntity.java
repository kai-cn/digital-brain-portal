package com.fxkj.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.chrono.IsoChronology;

import lombok.Data;
/**
 * 收费站昨日收费
 * @author Qiuchen
 * 2021年12月17日
 */
@Data
public class TollYesterDayFeeEntity {

	//收费站code
	private String tollCode;
	
	//收费站名称
	private String tollName;
	
	//昨日收费站收费金额
	private BigDecimal yesterdayMoney; 
	
	//昨日etc收费金额
	private BigDecimal yesterdayETCMoney;
	
	//昨日其他收费金额
	private BigDecimal yesterdayOtherMoney;
	
	//录入时间
	private LocalDateTime transDate;
	
	//排名
	private int rank;
}
