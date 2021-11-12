package com.kingroad.brainui.enums;

import com.kingroad.brainui.exception.BusinessException;

public enum CameraFaultEnum {

	NORMAL(0, "正常"),
	PING_FALSE(-1, "ping失败"),
	LINK_FALSE(1, "连接失败"),
	SOCKET_FALSE(2, "客户端心跳上报超时"),
	NO_NEW_DATA(3, "未接受到新的抓拍数据"),
	UNKNOW(44, "未知"),
	SOCKET_OVER_TIME(5, "设备心跳上报超时"),
	;
	
	private int status;
	
	private String faultName;

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public String getFaultName() {
		return faultName;
	}

	public void setFaultName(String faultName) {
		this.faultName = faultName;
	}

	private CameraFaultEnum(int status, String faultName) {
		this.status = status;
		this.faultName = faultName;
	}
	
	public static CameraFaultEnum getByStatus(int status) {
		for(CameraFaultEnum fault : CameraFaultEnum.values()) {
			if(fault.getStatus() == status) {
				return fault;
			}
		}
		throw new BusinessException("未定义的抓拍状态码");
	}
	
}
