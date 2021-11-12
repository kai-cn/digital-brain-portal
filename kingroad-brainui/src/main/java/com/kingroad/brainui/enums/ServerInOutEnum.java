package com.kingroad.brainui.enums;
/**
 * 服务区进出口枚举
 * @author DY-Qiuchen
 *
 */
public enum ServerInOutEnum {

	in("1", "入口" , "add"),
	
	out("2", "出口", "div");
	
	private String type;
	
	private String name;
	
	private String method;

	private ServerInOutEnum(String type, String name, String method) {
		this.type = type;
		this.name = name;
		this.method = method;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getMethod() {
		return method;
	}

	public void setMethod(String method) {
		this.method = method;
	}
}
