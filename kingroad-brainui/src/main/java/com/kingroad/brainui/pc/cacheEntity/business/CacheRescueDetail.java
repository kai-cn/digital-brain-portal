package com.kingroad.brainui.pc.cacheEntity.business;

import com.kingroad.brainui.pc.cacheEntity.business.inside.SafPointDto;
import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
@ApiModel(description = "安监救援详情")
@RedisCacheData("CACHE_RESCUE_DETAIL")
public class CacheRescueDetail {

    @ApiModelProperty("事故点")
    @RedisCacheField(value = "accidentPoint", type = RedisCacheFieldTypeEnum.LIST)
    private List<SafPointDto> accidentPoint;

    @ApiModelProperty("故障点")
    @RedisCacheField(value = "troublePoint", type = RedisCacheFieldTypeEnum.LIST)
    private List<SafPointDto> troublePoint;
}
