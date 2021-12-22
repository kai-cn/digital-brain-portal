package com.kingroad.brainui.enums;

import org.apache.commons.lang3.StringUtils;

public enum CarPlateColorEnum {

	color_blue("0", "蓝色"),
	color_yellow("1", "黄色"),
	color_black("2", "黑色"),
	color_white("3", "白色"),
	color_gradient_green("4", "渐变绿色"),
	color_yellow_green("5", "黄绿双拼色"),
	color_blue_white("6", "蓝白渐变色"),
	color_temp("7", "临时牌照"),
	color_not_true("9", "未确定"),
	color_green("11", "绿色"),
	color_red("12", "红色");
	
	private String code;
	
	private String name;

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	private CarPlateColorEnum(String code, String name) {
		this.code = code;
		this.name = name;
	}

	public static String getNameByColorCode(String colorCode) {
		if(StringUtils.isBlank(colorCode)) {
			return null;
		}
		CarPlateColorEnum[] values = CarPlateColorEnum.values();
		for (CarPlateColorEnum carPlateColorEnum : values) {
			if(carPlateColorEnum.getCode().equals(colorCode)) {
				return carPlateColorEnum.getName();
			}
		}
		return null;
	}
}
