package com.kingroad.brainui.enums;
/**
 * 
 * @author Qiuchen
 * 2021年5月28日
 */
public enum ServerMonitorSourceEnum {

	inFieldResource("内场", 1),
	outFieldResource("外场", 2),
	gasStationResource("加油站", 3),
	inOutMonitorResource("出入口监控", 4)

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
