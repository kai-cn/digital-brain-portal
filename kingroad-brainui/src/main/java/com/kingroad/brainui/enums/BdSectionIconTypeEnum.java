package com.kingroad.brainui.enums;

import org.apache.commons.lang3.StringUtils;

/**
 * 百度路段拥堵绑定UGC事件类型枚举
 * @author Qiuchen
 * @date 2021年12月16日
 */
public enum BdSectionIconTypeEnum {

	jammed_non_ugc("-1", "为无绑定的UGC事件"),
	
	jammed_ugc("101", "拥堵"),
	
	jammed_traffic("102", "交通事故"),
	
	jammed_fault("105", "故障车"),
	
	jammed_plash("405", "积水"),
	
	jammed_heavy("401", "大雾"),
	
	jammed_freeze("403", "结冰"),
	
	jammed_snows("404", "积雪"),
	
	jammed_roadwork("110", "施工"),
	
	jammed_traffic_control("103", "交通管制"),
	
	jammed_danger("107", "危险"),
	;
	
	private String code;
	
	private String name;
	
	private BdSectionIconTypeEnum(String code, String name) {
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
	
	public static BdSectionIconTypeEnum getEnumByCode(String code) {
		if(StringUtils.isBlank(code)) {
			return null;
		}
		for(BdSectionIconTypeEnum bdenum : BdSectionIconTypeEnum.values()) {
			if(bdenum.getCode().equals(code)) {
				return bdenum;
			}
		}
		return null;
	}
	
	public static String getNameByCode(String code) {
		BdSectionIconTypeEnum enumByCode = getEnumByCode(code);
		return enumByCode == null ? null : enumByCode.getName();
	}
}
