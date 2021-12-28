package com.kingroad.brainui.pc.cacheEntity.business;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "机电详细信息")
@RedisCacheData("CACHE_ELECTROMECHANICAL_DETAIL")
public class CacheElectromechanicalDetail {

    @ApiModelProperty("故障级别  [0:正常,1:一般,2:严重,3:轻微] ")
    @RedisCacheField(value = "level", type = RedisCacheFieldTypeEnum.FIELD)
    private String level;

    @ApiModelProperty("管理中心编码")
    @RedisCacheField(value = "orgId", type = RedisCacheFieldTypeEnum.FIELD)
    private String orgId;

    @ApiModelProperty("管理中心名称")
    @RedisCacheField(value = "orgName", type = RedisCacheFieldTypeEnum.FIELD)
    private String orgName;

    @ApiModelProperty("设备id")
    @RedisCacheField(value = "deviceId", type = RedisCacheFieldTypeEnum.FIELD)
    private String deviceId;

    @ApiModelProperty("设备名称")
    @RedisCacheField(value = "deviceName", type = RedisCacheFieldTypeEnum.FIELD)
    private String deviceName;

    @ApiModelProperty("路段名称")
    @RedisCacheField(value = "sectionName", type = RedisCacheFieldTypeEnum.FIELD)
    private String sectionName;

    @ApiModelProperty("路段编码")
    @RedisCacheField(value = "sectionCode", type = RedisCacheFieldTypeEnum.FIELD)
    private String sectionCode;

    @ApiModelProperty("经度")
    @RedisCacheField(value = "longitude", type = RedisCacheFieldTypeEnum.FIELD)
    private String longitude;

    @ApiModelProperty("纬度")
    @RedisCacheField(value = "latitude", type = RedisCacheFieldTypeEnum.FIELD)
    private String latitude;

    @ApiModelProperty("状态 [0:未工作 1:工作中]")
    @RedisCacheField(value = "status", type = RedisCacheFieldTypeEnum.FIELD)
    private String status;
}
