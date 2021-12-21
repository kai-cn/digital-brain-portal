package com.kingroad.brainui.enums;

import org.apache.commons.lang3.StringUtils;

/**
 * 百度收费站拥堵变化情况枚举
 * @author Qiuchen
 * 2021年12月16日
 */
public enum BdTollContinueCongestStatusEnum {

	toll_jammed_happen("1", "发生拥堵"),
	
	toll_jammed_slow("2", "拥堵减缓"),
	
	toll_jammed_intensify("3", "拥堵加剧"),
	;
	
	private String code;
	
	private String name;

	private BdTollContinueCongestStatusEnum(String code, String name) {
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
	
	public static BdTollContinueCongestStatusEnum getEnumByCode(String code) {
		if(StringUtils.isBlank(code)) {
			return null;
		}
		for(BdTollContinueCongestStatusEnum bdenum : BdTollContinueCongestStatusEnum.values()) {
			if(bdenum.getCode().equals(code)) {
				return bdenum;
			}
		}
		return null;
	}
	
	public static String getNameByCode(String code) {
		BdTollContinueCongestStatusEnum enumByCode = getEnumByCode(code);
		return enumByCode == null ? null : enumByCode.getName();
	}
}
