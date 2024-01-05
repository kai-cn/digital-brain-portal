package com.kingroad.brainui.pc.cacheentity.basics;

import com.kingroad.brainui.pc.cacheentity.basics.inside.RescueEventsDto;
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
 * @desc 重大救援事件类型-redis实体类
 */
@Data
@ApiModel(description = "清障救援——重大救援事件类型")
@RedisCacheData("CACHE_MAJOR_RESCUE_EVENTS")
public class MajorRescueEventsCache {

    @ApiModelProperty("事件列表")
    @RedisCacheField(value = "countRescueEventByType", type = RedisCacheFieldTypeEnum.LIST)
    private List<RescueEventsDto> countRescueEventByType;

    @ApiModelProperty("重大事故总数")
    @RedisCacheField("rescueEventTotalNums")
    private String rescueEventTotalNums;

}
