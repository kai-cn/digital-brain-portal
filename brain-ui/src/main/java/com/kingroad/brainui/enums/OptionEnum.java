package com.kingroad.brainui.enums;

import java.util.Arrays;
import java.util.List;

import com.kingroad.brainui.constant.ElectromechanicalConstant;

/**
 * 选项栏枚举
 * @author DY-Qiuchen
 *
 */
public enum OptionEnum {

	close_toll("收费站封闭", 1, "1", "个", "1", "0"),
	
	alarm_toll("拥堵预警", 2, "1", "个", "2", "4"),
	
	alarm_dh("动环预警", 3, "1", "个", "7", "7"),
	
	manage_lane("车道管控", 4, "1", "个", "3", "1"),
	
	help("求助救援", 6, "2", "起", "4", "5"),
	
	ly("两客一危", 5, "2", "对", "5", "6"),
	
	alarm_tunnel("隧道预警", 2, "5", "座", "8", "8"),;
	
	private String title;
	
	private int sort;
	
	private String optionType;
	
	private String unit;
	
	/**
	 * 类型  根据对应类型查询对应的缓存，用于后端逻辑辨识
	 */
	private String type;
	
	/**
	 * 唯一标识(9不可用), 不可修改
	 */
	private String key;

	public String getKey() {
		return key;
	}

	public void setKey(String key) {
		this.key = key;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public int getSort() {
		return sort;
	}

	public void setSort(int sort) {
		this.sort = sort;
	}

	public void setUnit(String unit) {
		this.unit = unit;
	}
	
	public String getOptionType() {
		return optionType;
	}

	public void setOptionType(String optionType) {
		this.optionType = optionType;
	}

	public String getUnit() {
		return unit;
	}

	private OptionEnum(String title, int sort, String optionType, String unit, String type, String key) {
		this.title = title;
		this.sort = sort;
		this.optionType = optionType;
		this.unit = unit;
		this.type = type;
		this.key = key;
	}

	public static List<OptionEnum> getByType(String type){
		switch(type) {
		case ElectromechanicalConstant.CROSS_FLAG_SERVER_AREA://服务区
			return Arrays.asList(ly, help);
		case ElectromechanicalConstant.CROSS_FLAG_TUNNEL://隧道
			return Arrays.asList(alarm_tunnel);
		}
		return Arrays.asList(close_toll, alarm_toll, alarm_dh, manage_lane, help);
	}
	
}
