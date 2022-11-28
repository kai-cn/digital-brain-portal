package com.kingroad.brainui.phone.gantry.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;
@Data
@ApiModel(description = "门架信息")
public class GantryDto {

	@ApiModelProperty("门架编码")
	private String code;

	@ApiModelProperty("路段编码")
	private String sectionCode;

	@ApiModelProperty("纬度")
	private String latitude;

	@ApiModelProperty("经度")
	private String longitude;

	@ApiModelProperty("门架名称")
	private String name;

	@ApiModelProperty("所属机构")
	private String orgName;

	@ApiModelProperty("位置")
	private String location;

	@ApiModelProperty("方向[0:上行, 1:下行]")
	private String direction;

	@ApiModelProperty("当日门架抓拍数")
	private int dayPhotoNum;

	@ApiModelProperty("抓拍设备信息")
	private List<CameraDeviceDto> cameras;

	@ApiModelProperty("流水信息")
	private List<FlowDto> flows;

	@ApiModelProperty("设备状态[0:正常, 1:异常]")
	private int deviceStatus;

	@ApiModelProperty("流水状态[0:正常, 1:异常]")
	private int flowStatus;

	@ApiModelProperty("附近 - 距离")
	private String nearbyDistance;

	@ApiModelProperty("GIS坐标类型 [1:收费站 2:服务区 3:隧道 4:桥梁 5:门架]")
	private String GISType;
}
