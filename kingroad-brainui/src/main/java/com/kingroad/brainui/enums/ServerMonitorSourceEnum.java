package com.kingroad.brainui.enums;
/**
 * 
 * @author Qiuchen
 * 2021年5月28日
 */
public enum ServerMonitorSourceEnum {

	inMonitorResource("入口监控", 2),
	outMonitorResource("出口监控", 3),
	outSquareMonitorResource("广场监控", 1),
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
