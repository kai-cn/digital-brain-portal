package com.kingroad.brainui.enums;

/**
 * 期间枚举
 * @author lew
 * @date 日期
 */
public enum PeriodEnum {

	/**
	 *
	 */
	YEAR("year", "年"),

	MONTH("month", "月"),

	DAY("day", "日");

	private String code;

	private String name;

	PeriodEnum(String code, String name){
		this.code = code;
		this.name = name;
	}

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
}
