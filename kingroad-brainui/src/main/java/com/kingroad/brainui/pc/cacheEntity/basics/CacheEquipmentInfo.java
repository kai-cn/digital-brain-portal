package com.kingroad.brainui.pc.cacheEntity.basics;

import com.kingroad.brainui.pc.cacheEntity.basics.inside.EquipmentDetailDto;
import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
@ApiModel(description = "大屏机电设备信息")
@RedisCacheData("CACHE_EQUIPMENT_INFO")
public class CacheEquipmentInfo {

    @ApiModelProperty("门架抓拍在线率")
    @RedisCacheField(value = "equipment",type = RedisCacheFieldTypeEnum.LIST)
    private List<EquipmentDetailDto> equipment;
}
