package com.kingroad.brainui.enums;

import java.util.List;

import com.kingroad.brainui.utils.StringUtil;

/**
 * 动环告警等级
 * 
 * @author Qiuchen
 * 2021年5月28日
 */
public enum TollDhEnum {

	NORMAL("正常", "1", 0),
	
	LEVEL_ONE("一级警告", "2", 1),
	
	LEVEL_TWO("二级警告", "3", 2),
	
	LEVEL_THREE("三级警告", "4", 3),
	
	LEVEL_FOUR("四级警告", "5", 4),
	;
	private String name;
	
	private String level;
	
	private int code;

	public int getCode() {
		return code;
	}

	public void setCode(int code) {
		this.code = code;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getLevel() {
		return level;
	}

	public void setLevel(String level) {
		this.level = level;
	}

	private TollDhEnum(String name, String level, int code) {
		this.name = name;
		this.level = level;
		this.code = code;
	}
	
	public static TollDhEnum getMaxLevel(List<String> levelStrs) {
		int i = 0;
		for (String str : levelStrs) {
			int transChineseNum = StringUtil.transChineseNum(str);
			if(transChineseNum > i) {
				i = transChineseNum;
			}
		}
		TollDhEnum[] values = TollDhEnum.values();
		for (TollDhEnum tollDhEnum : values) {
			if(tollDhEnum.getCode() == i) return tollDhEnum;
		}
		return NORMAL;
	}
}
