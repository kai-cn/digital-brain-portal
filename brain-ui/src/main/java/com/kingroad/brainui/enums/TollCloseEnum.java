package com.kingroad.brainui.enums;

public enum TollCloseEnum {

	TOLL_CLOSE("0", "收费站全关闭"),
	
	TOLL_OPEN("1", "收费站全开启"),
	
	TOLL_IN_CLOSE("2", "收费站入口全关闭"),
	
	TOLL_OUT_CLOSE("3", "收费站出口全关闭");
	
	private String code;
	
	private String content;

	public String getContent() {
		return content;
	}

	public void setContent(String content) {
		this.content = content;
	}

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	private TollCloseEnum(String code, String content) {
		this.code = code;
		this.content = content;
	}
	
	
}
