package com.kingroad.brainui.enums;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.StringUtils;

import com.kingroad.brainui.constant.ElectromechanicalConstant;

public enum CarNameEnum {
	
	car_type_bus1(ElectromechanicalConstant.CAR_TYPE_BUS, "1", "客一"),
	
	car_type_bus2(ElectromechanicalConstant.CAR_TYPE_BUS, "2", "客二"),
	
	car_type_bus3(ElectromechanicalConstant.CAR_TYPE_BUS, "3", "客三"),
	
	car_type_bus4(ElectromechanicalConstant.CAR_TYPE_BUS, "4", "客四"),
	
	car_type_truck1(ElectromechanicalConstant.CAR_TYPE_TRUCK, "11", "货一"),
	
	car_type_truck2(ElectromechanicalConstant.CAR_TYPE_TRUCK, "12", "货二"),
	
	car_type_truck3(ElectromechanicalConstant.CAR_TYPE_TRUCK, "13", "货三"),
	
	car_type_truck4(ElectromechanicalConstant.CAR_TYPE_TRUCK, "14", "货四"),
	
	car_type_truck5(ElectromechanicalConstant.CAR_TYPE_TRUCK, "15", "货五"),
	
	car_type_truck6(ElectromechanicalConstant.CAR_TYPE_TRUCK, "16", "货六"),
	
	car_type_work1(ElectromechanicalConstant.CAR_TYPE_WORK, "21", "作一"),
	
	car_type_work2(ElectromechanicalConstant.CAR_TYPE_WORK, "22", "作二"),
	
	car_type_work3(ElectromechanicalConstant.CAR_TYPE_WORK, "23", "作三"),
	
	car_type_work4(ElectromechanicalConstant.CAR_TYPE_WORK, "24", "作四"),
	
	car_type_work5(ElectromechanicalConstant.CAR_TYPE_WORK, "25", "作五"),
	
	car_type_work6(ElectromechanicalConstant.CAR_TYPE_WORK, "26", "作六");
	
	private String type;
	
	private String key;
	
	private String name;

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getKey() {
		return key;
	}

	public void setKey(String key) {
		this.key = key;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	private CarNameEnum(String type, String key, String name) {
		this.type = type;
		this.key = key;
		this.name = name;
	}

	public static List<CarNameEnum> getByCarType(String carType) {
		CarNameEnum[] values = CarNameEnum.values();
		List<CarNameEnum> result = new ArrayList<>(values.length);
		if(StringUtils.isBlank(carType)) {
			return result;
		}
		for (CarNameEnum value : values) {
			if(carType.equals(value.getType())) {
				result.add(value);
			}
		}
		return result;
	}

	public static String getKeyByName(String name) {
		if(StringUtils.isBlank(name)) {
			return null;
		}
		CarNameEnum[] values = CarNameEnum.values();
		for (CarNameEnum car : values) {
			if(car.getName().equals(name)) {
				return car.getKey();
			}
		}
		return null;
	}
	
	public static CarNameEnum getByKey(String key) {
		if(StringUtils.isBlank(key)) {
			return null;
		}
		CarNameEnum[] values = CarNameEnum.values();
		for (CarNameEnum car : values) {
			if(car.getKey().equals(key)) {
				return car;
			}
		}
		return null;
	}
}
