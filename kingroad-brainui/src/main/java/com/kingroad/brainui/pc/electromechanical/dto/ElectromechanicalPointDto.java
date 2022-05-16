package com.kingroad.brainui.pc.electromechanical.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(description = "故障点详情实体类")
public class ElectromechanicalPointDto {

	@ApiModelProperty("故障id")
	private String breakdownId;

	@ApiModelProperty("故障状态")
	private String breakdownStatus;

	@ApiModelProperty("桩号")
	private String stake;

	@ApiModelProperty("管理中心编码")
	private String orgId;

	@ApiModelProperty("管理中心名称")
	private String orgName;

    @ApiModelProperty("故障级别  [0:正常,3:轻微,2:一般,1:严重] ")
    private String level;

	@ApiModelProperty("设备id")
	private String deviceId;

	@ApiModelProperty("设备名称")
	private String deviceName;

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

	@ApiModelProperty("方向")
	private String direction;

	@ApiModelProperty("路网路段编码")
	private String sectionCodeLw;

	@ApiModelProperty("路网路段名称")
	private String sectionNameLw;

}
