package com.kingroad.brainui.enums;

import org.apache.commons.lang3.StringUtils;

import com.kingroad.brainui.constant.ElectromechanicalConstant;
public enum CarTypeEnum {

	car_type_bus(ElectromechanicalConstant.CAR_TYPE_BUS, "客车统计", 2),
	
	car_type_truck(ElectromechanicalConstant.CAR_TYPE_TRUCK, "货车统计", 1),
	
	car_type_work(ElectromechanicalConstant.CAR_TYPE_WORK, "作业车统计", 3);
	
	private String type;
	
	private String name;
	
	private Integer sort;

	public Integer getSort() {
		return sort;
	}

	public void setSort(Integer sort) {
		this.sort = sort;
	}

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

	private CarTypeEnum(String type, String name, Integer sort) {
		this.type = type;
		this.name = name;
		this.sort = sort;
	}
	
	public static String getNameByType(String type) {
		if(StringUtils.isBlank(type)) {
			return null;
		}
		CarTypeEnum[] values = CarTypeEnum.values();
		for (CarTypeEnum car : values) {
			if(car.getType().contentEquals(type)) {
				return car.getName();
			}
		}
		return null;
	}
	
}
