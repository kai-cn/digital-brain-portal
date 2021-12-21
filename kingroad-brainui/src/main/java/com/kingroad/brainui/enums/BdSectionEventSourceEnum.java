package com.kingroad.brainui.enums;

import org.apache.commons.lang3.StringUtils;

/**
 * 百度路段拥堵拥堵事件类型枚举
 * @author Qiuchen
 * @date 2021年12月16日
 */
public enum BdSectionEventSourceEnum {

	jammed_hard("1", "高疑似事件拥堵"),
	
	jammed_abnormal("2", "异常拥堵"),
	
	jammed_normal("3", "常规拥堵"),
	;
	
	private String code;
	
	private String name;
	
	private BdSectionEventSourceEnum(String code, String name){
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
	
	/**
	 * 根据拥堵事件code获取百度路段拥堵状态描述
	 * @param code 
	 * @return
	 */
	public static String getNameByCode(String code) {
		BdSectionEventSourceEnum enumByCode = getEnumByCode(code);
		return enumByCode == null ? null : enumByCode.getName();
	}
	
	/**
	 * 根据拥堵事件code获取百度路段拥堵枚举
	 * @param code 
	 * @return
	 */
	public static BdSectionEventSourceEnum getEnumByCode(String code) {
		if(StringUtils.isBlank(code)) {
			return null;
		}
		for(BdSectionEventSourceEnum bdEnum : BdSectionEventSourceEnum.values()) {
			if(bdEnum.getCode().equals(code)) {
				return bdEnum;
			}
		}
		return null;
	}
}
