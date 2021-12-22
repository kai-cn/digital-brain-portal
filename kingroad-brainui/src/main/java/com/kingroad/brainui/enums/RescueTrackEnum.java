package com.kingroad.brainui.enums;

public enum RescueTrackEnum {

	accept("接受", 0, 0),
	
	start("出发", 1, 0),
	
	online("途中", 2, 0),
	
	arrive("到达", 3, 1),
	
	safety("安控", 4, 1),
	
	begin("开始", 5, 1),
	
	leave("撤离", 6, 1),
	
	end("结束", 7, 2);
	
	private String statusName;
	
	private Integer index;
	
	private Integer lineStatus;

	public String getStatusName() {
		return statusName;
	}

	public void setStatusName(String statusName) {
		this.statusName = statusName;
	}

	public Integer getIndex() {
		return index;
	}

	public void setIndex(Integer index) {
		this.index = index;
	}

	public Integer getLineStatus() {
		return lineStatus;
	}

	public void setLineStatus(Integer lineStatus) {
		this.lineStatus = lineStatus;
	}

	private RescueTrackEnum(String statusName, Integer index, Integer lineStatus) {
		this.statusName = statusName;
		this.index = index;
		this.lineStatus = lineStatus;
	}
	
	public static Integer getIndexByStatusName(String name) {
		if(name == null) {
			return null;
		}
		RescueTrackEnum[] values = RescueTrackEnum.values();
		for (RescueTrackEnum value : values) {
			if(value.getStatusName().equals(name)) {
				return value.getIndex();
			}
		}
		return null;
	}
	
	public static RescueTrackEnum getByStatusName(String name) {
		if(name == null) {
			return null;
		}
		RescueTrackEnum[] values = RescueTrackEnum.values();
		for (RescueTrackEnum value : values) {
			if(value.getStatusName().equals(name)) {
				return value;
			}
		}
		return null;
	}
	
	public static boolean isEnd(Integer index) {
		return index != null && index == end.index;
	}
	
	public static boolean isEnd(RescueTrackEnum rte) {
		return end == rte;
	}
}
