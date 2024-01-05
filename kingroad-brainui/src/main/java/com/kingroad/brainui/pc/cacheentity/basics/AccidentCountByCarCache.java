package com.kingroad.brainui.pc.cacheentity.basics;

import com.kingroad.brainui.pc.cacheentity.basics.inside.CarTypeDto;
import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * @author Lew
 * @since 2022-05-19
 *
 * @desc 事件车辆类型构成-redis实体类
 */
@Data
@ApiModel(description = "清障救援——事件车辆类型构成")
@RedisCacheData("CACHE_ACCIDENT_COUNT_BY_CAR")
public class AccidentCountByCarCache {

    @ApiModelProperty("按月统计事故")
    @RedisCacheField(value = "countByMonthWithAccident", type = RedisCacheFieldTypeEnum.LIST)
    private List<CarTypeDto> countByMonthWithAccident;

    @ApiModelProperty("按年统计事故")
    @RedisCacheField(value = "countByYearWithAccident", type = RedisCacheFieldTypeEnum.LIST)
    private List<CarTypeDto> countByYearWithAccident;

    @ApiModelProperty("按月统计故障")
    @RedisCacheField(value = "countByMonthWithFault", type = RedisCacheFieldTypeEnum.LIST)
    private List<CarTypeDto> countByMonthWithFault;

    @ApiModelProperty("按年统计故障")
    @RedisCacheField(value = "countByYearWithFault", type = RedisCacheFieldTypeEnum.LIST)
    private List<CarTypeDto> countByYearWithFault;

}
