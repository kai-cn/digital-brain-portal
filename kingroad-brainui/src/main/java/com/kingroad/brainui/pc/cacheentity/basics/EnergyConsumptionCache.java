package com.kingroad.brainui.pc.cacheentity.basics;

import com.kingroad.brainui.pc.cacheentity.basics.inside.EnergyDto;
import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

/**
 * @author zzj
 * @ClassName EnergyConsumptionCache
 * @Description 能耗管理
 * @Date 2023/8/15 15:43
 * @Version 1.0.0
 **/
@ApiModel("能耗管理缓存实体")
@RedisCacheData("CACHE_ELECTROMECHANICAL_ENERGY")
@Getter
@Setter
public class EnergyConsumptionCache {

    @ApiModelProperty("能耗")
    @RedisCacheField(value = "energy", type = RedisCacheFieldTypeEnum.LIST)
    private List<EnergyDto> energy;

}
