package com.fxkj.dto;

import lombok.Data;

import java.util.Map;

/**
 * @Author: jiaokunpeng
 * @Date: 2021/11/24 09:43
 */
@Data
public class EquipmentDto {

	private String id;

	private String groupId;

	private String groupName;

	private String zdsbType;

	private String czsb;

	private String sccj;

	private String sbxlh;

	private String isZx;

	private String isGl;

	private String carNo;

	private String otherParam;

	private Map<?, ?> otherParamMap;

	private String smallType;

	private String engineNo;

	private String fencieIds;

	private String vhcName;

	private double lng;

	private double lat;

	private double lngBd;

	private double latBd;
	
	private double lng84;
	
	private double lat84;

	private double oldLng;

	private double oldLat;

	private double oldLngBd;

	private double oldLatBd;

	private String uploadTime;

	private double angle;

	private String type;

	private String latitude;

	private String longitude;
}
