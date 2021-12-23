package com.kingroad.brainui.pc.cacheEntity.toll;

import com.kingroad.brainui.pc.tollAge.dto.TollLaneDto;
import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
@ApiModel(description = "收费站车道状态")
@RedisCacheData("CACHE_TOLLAGE_LANE_STATUS")
public class CacheTollLaneStatus {

    @ApiModelProperty("收费站车道状态")
    @RedisCacheField(value = "tollCode",type = RedisCacheFieldTypeEnum.LIST)
    private List<TollLaneDto> tollCode;
}
