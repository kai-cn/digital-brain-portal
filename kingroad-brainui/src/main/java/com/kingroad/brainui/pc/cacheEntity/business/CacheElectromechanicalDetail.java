package com.kingroad.brainui.pc.cacheEntity.business;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "机电详细信息")
@RedisCacheData("CACHE_ELECTROMECHANICAL_DETAIL")
public class CacheElectromechanicalDetail {
	
	@RedisCacheField
	@ApiModelProperty("故障id")
	private String breakdownId;

	@RedisCacheField
	@ApiModelProperty("故障状态")
	private String breakdownStatus;

	@RedisCacheField
	@ApiModelProperty("桩号")
	private String stake;

    @ApiModelProperty("故障级别  [0:正常,3:轻微,1:一般,2:严重] ")
    @RedisCacheField
    private String level;

    @RedisCacheField
    @ApiModelProperty("管理中心编码")
    private String orgId;

    @RedisCacheField
    @ApiModelProperty("管理中心名称")
    private String orgName;

    @RedisCacheField
    @ApiModelProperty("设备id")
    private String deviceId;

    @RedisCacheField
    @ApiModelProperty("设备名称")
    private String deviceName;

    @RedisCacheField
    @ApiModelProperty("路段名称")
    private String sectionName;

    @RedisCacheField
    @ApiModelProperty("路段编码")
    private String sectionCode;

    @RedisCacheField
    @ApiModelProperty("经度")
    private String longitude;

    @RedisCacheField
    @ApiModelProperty("纬度")
    private String latitude;

    @RedisCacheField
    @ApiModelProperty("状态 [0:未工作 1:工作中]")
    private String status;
}
