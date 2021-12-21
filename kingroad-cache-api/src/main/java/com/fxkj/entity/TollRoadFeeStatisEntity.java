package com.fxkj.entity;


import java.math.BigDecimal;


import lombok.Data;
/**
 * 联网收费
 * @author Qiuchen
 * 2021年12月17日
 */
@Data
public class TollRoadFeeStatisEntity {

	//昨日路段总收费
	private BigDecimal total;
	
	//昨日收费第一路段的收费
	private BigDecimal firstNum;
	
	//昨日收费第一路段的编码
	private String sectionCode;
	
	//昨日收费第一路段的名称
	private String sectionName;
}
