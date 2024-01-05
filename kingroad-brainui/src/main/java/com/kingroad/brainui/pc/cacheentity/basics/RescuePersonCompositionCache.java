package com.kingroad.brainui.pc.cacheentity.basics;

import com.kingroad.brainui.pc.cacheentity.basics.inside.PersonStatics;
import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@ApiModel(description = "救援人员构成")
@RedisCacheData("CACHE_RESCUE_PERSON_COMPOSE")
@NoArgsConstructor
@AllArgsConstructor
public class RescuePersonCompositionCache {

    @ApiModelProperty("人员列表")
    @RedisCacheField(value = "personStatistics", type = RedisCacheFieldTypeEnum.LIST)
    private List<PersonStatics> personStatisticsList;
}
