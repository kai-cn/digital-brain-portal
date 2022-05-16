package com.kingroad.brainui.pc.cacheEntity.basics;

import com.kingroad.brainui.pc.cacheEntity.basics.inside.ManageCenterFlowRankDto;
import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
@ApiModel(description = "中心流量排名")
@RedisCacheData("MANAGE_CENTER_FLOW_RANK_CACHE")
public class ManageCenterFlowRankCache {

    @RedisCacheField(value = "orgFlowList", type = RedisCacheFieldTypeEnum.LIST)
    private List<ManageCenterFlowRankDto> manageCenterFlowRankDtoList;
}
