package com.kingroad.brainui.pc.bigScreen.dto;

import com.kingroad.brainui.pc.cacheEntity.basics.inside.CarTypeDto;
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
@ApiModel(description = "清障救援——频发路段")
@RedisCacheData("CACHE_FREQUENT_INCIDENT")
public class FreqIncidCache {

    @ApiModelProperty("路段列表")
    @RedisCacheField(value = "list", type = RedisCacheFieldTypeEnum.LIST)
    private List<SectionIndDto> list;

}
