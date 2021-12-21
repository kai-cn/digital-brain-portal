package com.fxkj.entity;

import java.math.BigDecimal;

import lombok.Data;
/**
 * 路段昨日收费
 * @author Qiuchen
 * 2021年12月17日
 */
@Data
public class SectionYesterDayEntity {

	//路段编码
	private String sectionCode;
	
	//路段名称
	private String sectionName;
	
	//昨日收费
	private BigDecimal num;
	
	//昨日收费排名
	private Integer rank;
}
