package com.fxkj.entity;

import java.util.List;

import lombok.Data;
/**
 * 统计昨日费用
 * @author Qiuchen
 * 2021年12月17日
 */
@Data
public class StatisEntity {

	//路段昨日收费
	private List<SectionYesterDayEntity> sydes;
	
	//业务收费
	private TollFeeEntity tfe;
	
	//联网收费
	private TollRoadFeeStatisEntity trfse;
	
	//收费站昨日收费
	private List<TollYesterDayFeeEntity> tydfes;
}
