package com.kingroad.brainui.pc.cacheentity.business;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "机电详细信息")
@RedisCacheData("CACHE_ELECTROMECHANICAL_DETAIL")
public class CacheElectromechanicalDetail {

	@RedisCacheField("breakdownId")
	@ApiModelProperty("故障id")
	private String breakdownId;

	@RedisCacheField("breakdownStatus")
	@ApiModelProperty("故障状态")
	private String breakdownStatus;

	@RedisCacheField("stake")
	@ApiModelProperty("桩号")
	private String stake;

    @ApiModelProperty("故障级别  [0:正常,3:轻微,1:一般,2:严重] ")
    @RedisCacheField("level")
    private String level;

    @RedisCacheField("orgId")
    @ApiModelProperty("管理中心编码")
    private String orgId;

    @RedisCacheField("orgName")
    @ApiModelProperty("管理中心名称")
    private String orgName;

    @RedisCacheField("deviceId")
    @ApiModelProperty("设备id")
    private String deviceId;

    @RedisCacheField("deviceName")
    @ApiModelProperty("设备名称")
    private String deviceName;

    @RedisCacheField("sectionName")
    @ApiModelProperty("路段名称")
    private String sectionName;

    @RedisCacheField("sectionCode")
    @ApiModelProperty("路段编码")
    private String sectionCode;

    @RedisCacheField("longitude")
    @ApiModelProperty("经度")
    private String longitude;

    @RedisCacheField("latitude")
    @ApiModelProperty("纬度")
    private String latitude;

    @RedisCacheField("status")
    @ApiModelProperty("状态 [0:未工作 1:工作中]")
    private String status;

    @RedisCacheField("direction")
    @ApiModelProperty("方向")
    private String direction;

    @RedisCacheField("sectionCodeLw")
    @ApiModelProperty("路网路段编码")
    private String sectionCodeLw;

    @RedisCacheField("sectionNameLw")
    @ApiModelProperty("路网路段名称")
    private String sectionNameLw;
}
