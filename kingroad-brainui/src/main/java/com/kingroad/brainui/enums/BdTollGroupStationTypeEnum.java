package com.kingroad.brainui.enums;

import org.apache.commons.lang3.StringUtils;
/**
 * 百度收费站站点组类型枚举
 * @author Qiuchen
 * 2021年12月16日
 */
public enum BdTollGroupStationTypeEnum {

	toll_main_line("1", "主线收费站"),
	
	toll_interflow_line("2", "互通收费站"),
	;
	
	private String code;
	
	private String name;
	
	private BdTollGroupStationTypeEnum(String code, String name) {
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
	
	
	public static BdTollGroupStationTypeEnum getEnumByCode(String code) {
		if(StringUtils.isBlank(code)) {
			return null;
		}
		for(BdTollGroupStationTypeEnum bdenum : BdTollGroupStationTypeEnum.values()) {
			if(bdenum.getCode().equals(code)) {
				return bdenum;
			}
		}
		return null;
	}
	
	public static String getNameByCode(String code) {
		BdTollGroupStationTypeEnum enumByCode = getEnumByCode(code);
		return enumByCode == null ? null : enumByCode.getName();
	}
}
