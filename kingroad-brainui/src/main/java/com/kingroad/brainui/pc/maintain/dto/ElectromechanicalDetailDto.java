package com.kingroad.brainui.pc.maintain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(description = "机电详情")
public class ElectromechanicalDetailDto {
	
	@ApiModelProperty("故障id")
	private String breakdownId;

	@ApiModelProperty("故障状态")
	private String breakdownStatus;

    @ApiModelProperty("管理中心编码")
    private String orgId;

    @ApiModelProperty("管理中心名称")
    private String orgName;

    @ApiModelProperty("设备id")
    private String deviceId;

    @ApiModelProperty("设备名称")
    private String deviceName;

    @ApiModelProperty("故障级别  [1:轻微,2:一般,3:严重] ")
    private String level;

    @ApiModelProperty("路段名称")
    private String sectionName;

    @ApiModelProperty("路段编码")
    private String sectionCode;

    @ApiModelProperty("经度")
    private String longitude;

    @ApiModelProperty("纬度")
    private String latitude;

    @ApiModelProperty("状态 [0:未工作 1:工作中]")
    private String status;

    @ApiModelProperty("车牌号")
    private String carNo;

    @ApiModelProperty("角度")
    private String angle;

    @ApiModelProperty("类型 0:车辆 2:轻微故障 3:一般故障 4:严重故障 ")
    private String type;

    @ApiModelProperty("车辆类型名称")
    private String smallType;
}
