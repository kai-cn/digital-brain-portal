package com.kingroad.brainui.enums;

import lombok.Getter;
import org.apache.commons.lang3.StringUtils;

/**
 * HolidayEnum
 * 桥梁跨径类型
 *
 * @author lew
 * @date 2022-06-25 15:36
 */
@Getter
public enum HolidayEnum {

	/**
	 * 类型
	 */
	CY("0", "春运"),
	MIDAUTUMN("1", "中秋"),
	MEMORIAL("2", "清明"),
	MAYDAY("3", "五一"),
	CHINESENEWYEAR("4", "春节"),
	NATIONAL("5", "国庆"),
	DRAGON("6", "端午"),
	NEWYEAR("7", "元旦");

	private String code;

	private String name;

	HolidayEnum(String code, String name){
		this.code = code;
		this.name = name;
	}

	public static String getNameByCode(String code) {
		if(StringUtils.isBlank(code)) {
			return null;
		}
		HolidayEnum[] values = HolidayEnum.values();
		for (HolidayEnum bs : values) {
			if(bs.getCode().contentEquals(code)) {
				return bs.getName();
			}
		}
		return null;
	}

	public static String getCodeByName(String name) {
		if(StringUtils.isBlank(name)) {
			return null;
		}
		HolidayEnum[] values = HolidayEnum.values();
		for (HolidayEnum bs : values) {
			if(bs.getName().contentEquals(name)) {
				return bs.getCode();
			}
		}
		return null;
	}

}
