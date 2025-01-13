package com.kingroad.brainui.enums;
/**
 * 
 * @author Qiuchen
 * 2021年5月28日
 */
public enum ServerMonitorSourceEnum {

	/**
	 * 前场
	 */
	outFieldResource("前场", 1),
	gasStationResource("加油站", 2),
	chargePileResource("充电桩", 3),
	inFieldResource("内场", 4),
	spareResource("备用", 5)
//	inOutMonitorResource("出入口监控", 3),

//	internalResource("内部通道", 5)
	;
	
	private String name;
	
	private int sort;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getSort() {
		return sort;
	}

	public void setSort(int sort) {
		this.sort = sort;
	}

	private ServerMonitorSourceEnum(String name, int sort) {
		this.name = name;
		this.sort = sort;
	}
}
