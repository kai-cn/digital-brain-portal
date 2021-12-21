package com.kingroad.brainui.enums;

import org.apache.commons.lang3.StringUtils;

/**
 * 百度收费站拥堵类型枚举
 * @author Qiuchen
 * 2021年12月16日
 */
public enum BdTollCongsetTypeTypeEnum {

	toll_type_in("1", "入口排队"),
	
	toll_type_out("2", "出口排队"),
	
	toll_type_main_line("3", "主线拥堵"),
	
	toll_type_external("4", "外部路拥堵"),
	;
	
	private String code;
	
	private String name;
	
	private BdTollCongsetTypeTypeEnum(String code, String name) {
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
	
	public static BdTollCongsetTypeTypeEnum getEnumByCode(String code) {
		if(StringUtils.isBlank(code)) {
			return null;
		}
		for(BdTollCongsetTypeTypeEnum bdenum : BdTollCongsetTypeTypeEnum.values()) {
			if(bdenum.getCode().equals(code)) {
				return bdenum;
			}
		}
		return null;
	}
	
	public static String getNameByCode(String code) {
		BdTollCongsetTypeTypeEnum enumByCode = getEnumByCode(code);
		return enumByCode == null ? null : enumByCode.getName();
	}
}
