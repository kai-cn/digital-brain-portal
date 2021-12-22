package com.kingroad.brainui.enums;

import java.util.List;

/**
 * 两客一危服务区状态
 * 
 * 
 * @author DY-Qiuchen
 *
 */
public enum LyServerStateEnum {

	green("1"),
	
	yellow("2"),
	
	blue("3"),
	
	red("4");
	
	private String state;

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	private LyServerStateEnum(String state) {
		this.state = state;
	}
	
	/**
	 * 根据两客一危的数量给予服务区状态
	 * @param num
	 * @return
	 */
	public static LyServerStateEnum getLyServerStateEnum(Integer num) {
		if(num != null) {
			if(num == 0) return green;
			if(num < 5) return yellow;
			if(num < 10) return blue;
			return red;
		}
		return green;
	}
	
	/**
	 * 根据两客一危的数组给予服务区状态
	 * @param nums
	 * @return
	 */
	public static LyServerStateEnum getLyServerStateEnum(List<Integer> nums) {
		return getLyServerStateEnum(getMaxNum(nums));
	}

	private static Integer getMaxNum(List<Integer> nums) {
		if(nums != null && !nums.isEmpty()) {
			return nums.stream().sorted((num1, num2) -> {
				try {
					return num2 - num1;
				}catch(Exception e) {
					if(num1 == null) return 1;
					return -1;
				}
			}).findFirst().get();
		}
		return null;
	}
}
