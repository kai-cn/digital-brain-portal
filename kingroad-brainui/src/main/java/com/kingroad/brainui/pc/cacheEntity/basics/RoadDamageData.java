package com.kingroad.brainui.pc.cacheEntity.basics;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import lombok.Data;

/**
 * RoadDamageData Description
 *
 * @author Alec
 * @date 2023-08-30 18:07
 */
@Data
@RedisCacheData("CACHE_RAOD_DAMAGE_CLIAM")
public class RoadDamageData {

    @RedisCacheField(value = "data", type = RedisCacheFieldTypeEnum.OBJECT)
    private RoadDamageClaimCache data;
}
