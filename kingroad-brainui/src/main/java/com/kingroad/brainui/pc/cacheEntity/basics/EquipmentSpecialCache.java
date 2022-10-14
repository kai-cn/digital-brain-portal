package com.kingroad.brainui.pc.cacheEntity.basics;

import com.kingroad.brainui.pc.cacheEntity.basics.inside.SpecialDetailDto;
import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
@ApiModel(description = "机电养护专项统计")
@RedisCacheData("CACHE_EQUIPMENT_SPECIAL")
public class EquipmentSpecialCache {

    @ApiModelProperty("专项统计详情")
    @RedisCacheField(value = "specialStatistical", type = RedisCacheFieldTypeEnum.LIST)
    private List<SpecialDetailDto> specialStatistical;
}
