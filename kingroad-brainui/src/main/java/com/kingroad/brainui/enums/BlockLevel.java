package com.kingroad.brainui.enums;

/**
 * @description 拥堵级别
 */
public enum BlockLevel {
    /**
     * 缓存不存在，无法确定
     */
    V__1("-1"),
    /**
     * 畅通：绿色
     */
    V_0("0"),
    /**
     * 缓行：黄色
     */
    V_1("1"),
    /**
     * 拥堵：红色
     */
    V_2("2");

    private final String value;

    BlockLevel(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    public static BlockLevel getByLength(Integer length) {
        if (length == null) return V__1;
        return length < 50 ? V_0 : length < 200 ? V_1 : V_2;
    }
    
    public static boolean isBlock(BlockLevel block) {
    	switch(block) {
    	case V_1:
    	case V_2:
    		return true;
		default:
			return false;
    	}
    }
}
