package com.kingroad.brainui.enums;

/**
 * 期间枚举
 * @author lew
 * @date 日期
 */
public enum AccidentEnum {

	/**
	 *
	 */
	ACCIDENT("accident", "事故"),
	FAULT("fault", "故障"),
	TOTAL("total", "总数");

	private String code;

	private String name;

	AccidentEnum(String code, String name){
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
