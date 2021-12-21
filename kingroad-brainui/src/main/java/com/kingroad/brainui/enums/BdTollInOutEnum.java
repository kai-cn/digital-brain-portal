package com.kingroad.brainui.enums;

import org.apache.commons.lang3.StringUtils;

/**
 * 百度拥堵收费站站点出入口信息枚举
 * @author Qiuchen
 * 2021年12月16日
 */
public enum BdTollInOutEnum {

	in("1", "入口"),
	
	out("2", "出口"),
	;
	private String code;
	
	private String name;
	
	private BdTollInOutEnum(String code, String name) {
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
	
	public static BdTollInOutEnum getEnumByCode(String code) {
		if(StringUtils.isBlank(code)) {
			return null;
		}
		for(BdTollInOutEnum bdenum : BdTollInOutEnum.values()) {
			if(bdenum.getCode().equals(code)) {
				return bdenum;
			}
		}
		return null;
	}
	
	public static String getNameByCode(String code) {
		BdTollInOutEnum enumByCode = getEnumByCode(code);
		return enumByCode == null ? null : enumByCode.getName();
	}
}
