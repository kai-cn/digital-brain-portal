package com.kingroad.brainui.enums;

import com.kingroad.brainui.constant.ElectromechanicalConstant;
public enum CrossFlagEnum {

//	CROSS_TYPE_CAR(ElectromechanicalConstant.CROSS_FLAG_CAR, "车牌号", 1),
	
	CROSS_TYPE_GANTRY(ElectromechanicalConstant.CROSS_FLAG_GANTRY, "门架", 2),
	
	CROSS_TYPE_TOLL(ElectromechanicalConstant.CROSS_FLAG_TOLL, "收费站", 3),
	
	CROSS_TYPE_SERVER_AREA(ElectromechanicalConstant.CROSS_FLAG_SERVER_AREA, "服务区", 4),

	CROSS_TYPE_TUNNEL(ElectromechanicalConstant.CROSS_FLAG_TUNNEL, "隧道", 5);
	
	
	private String type;
	
	private String name;
	
	private Integer sort;

	public Integer getSort() {
		return sort;
	}

	public void setSort(Integer sort) {
		this.sort = sort;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	private CrossFlagEnum(String type, String name, Integer sort) {
		this.type = type;
		this.name = name;
		this.sort = sort;
	}
}
