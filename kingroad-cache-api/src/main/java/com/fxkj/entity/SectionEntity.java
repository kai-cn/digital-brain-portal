package com.fxkj.entity;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SectionEntity {

	//路线编码
	private String roadCode;
	//路线名称
	private String roadName;
	//路线开始桩号
	private Double startPileNo;
	//路线结束桩号
	private Double endPileNo;
	//路段名称
	private String sectionName;
	//路段编码
	private String sectionCode;
	//拥堵当日时长
	private BigDecimal duration;
	//拥堵时长排名
	private int rank;
	
	public boolean isMyRoad(String roadCode) {
		if(roadCode == null || "".equals(roadCode.trim())) {
			return false;
		}
		return roadCode.equals(this.roadCode) || roadCode.equals(this.roadName);
	}
	
	public boolean isMyPileNo(double pileNo, String roadCode) {
		if(roadCode == null || "".equals(roadCode.trim())) {
			return false;
		}
		return this.startPileNo <= pileNo && this.endPileNo > pileNo;
	}
}
