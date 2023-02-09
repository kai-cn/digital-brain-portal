package com.fxkj.entity.vo;

import lombok.Data;

/**
 * 机电详情信息vo
 *
 * @author yashon
 * @description TODO
 * @date 2021-12-18 11:22
 */
@Data
public class ElectricalMaintenanceDetailVo {

	// 故障
	private String breakdownId;
	// 故障状态
	private String breakdownStatus;
	// 设备id
	private String deviceId;
	// 设备名称
	private String deviceName;
	// 路段名称
	private String sectionName;
	// 路段code
	private String sectionCode;
	// 经度
	private String longitude;
	// 维度
	private String latitude;
	// 状态
	private String status;
	// 机构id
	private String orgId;
	// 机构名称
	private String orgName;
	// 故障等级
	private String level;
	// 桩号
	private String stake;
	// 方向
	private String direction;
	// 方向名称
	private String directionName;
	// 路网路段编码
	private String sectionCodeLw;
	// 路网路段名称
	private String sectionNameLw;

	private String sectionId;

	private String reportTime;
}
