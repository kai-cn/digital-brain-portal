package com.kingroad.brainui.enums;
/**
 * 服务区方向枚举
 * @author DY-Qiuchen
 *
 */
public enum ServerDirectionEnum {

	up("1", "上行服务区", 1),
	
	down("2", "下行服务区", 2);
	
	private String type;
	
	private String name;
	
	private int sort;

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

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

	private ServerDirectionEnum(String type, String name, int sort) {
		this.type = type;
		this.name = name;
		this.sort = sort;
	}
}
