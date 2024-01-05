package com.kingroad.brainui.pc.cacheentity.business;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "大屏机电设备在线率实体类")
@RedisCacheData("CACHE_EQUIPMENT_ONLINE")
public class CacheEquipmentOnline {

    @ApiModelProperty("门架在线率")
    @RedisCacheField(value = "gantryOnlinRate", type = RedisCacheFieldTypeEnum.FIELD)
    private String gantryOnlinRate;

    @ApiModelProperty("车道设备在线率")
    @RedisCacheField(value = "laneOnlinRate", type = RedisCacheFieldTypeEnum.FIELD)
    private String laneOnlinRate;

    @ApiModelProperty("情报板在线率")
    @RedisCacheField(value = "boardOnlinRate", type = RedisCacheFieldTypeEnum.FIELD)
    private String boardOnlinRate;

    @ApiModelProperty("监控视频在线率")
    @RedisCacheField(value = "vedioOnlinRate", type = RedisCacheFieldTypeEnum.FIELD)
    private String vedioOnlinRate;

    @ApiModelProperty("收费门架在线率")
    @RedisCacheField(value = "chargeGantryOnlineRate")
    private String chargeGantryOnlineRate;
}
