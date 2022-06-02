package com.kingroad.brainui.pc.cacheEntity.basics;

import com.kingroad.brainui.pc.cacheEntity.basics.inside.CarStatistics;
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
@ApiModel(description = "救援车辆构成")
@RedisCacheData("CACHE_RESCUE_CAR_COMPOSE")
@NoArgsConstructor
@AllArgsConstructor
public class RescueCarCompositionCache {

    @ApiModelProperty("车辆列表")
    @RedisCacheField(value = "carStatistics", type = RedisCacheFieldTypeEnum.LIST)
    private List<CarStatistics> carStatisticsList;
}
