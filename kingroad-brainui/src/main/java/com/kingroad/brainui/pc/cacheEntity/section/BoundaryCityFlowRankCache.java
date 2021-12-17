package com.kingroad.brainui.pc.cacheEntity.section;

import com.kingroad.brainui.pc.cacheEntity.section.inside.BoundaryCityInsideDto;
import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * @Author: jiaokunpeng
 * @Date: 2021/12/15 09:15
 */
@Data
@ApiModel(description = "省界/地市流量排名")
@RedisCacheData("BOUNDARY_CITY_FLOW_RANK_CACHE")
public class BoundaryCityFlowRankCache {

    @ApiModelProperty("流量")
    @RedisCacheField(value = "boundaryFlowList", type = RedisCacheFieldTypeEnum.LIST)
    private List<BoundaryCityInsideDto> boundaryFlowList;

    @ApiModelProperty("流量")
    @RedisCacheField(value = "cityFlowList", type = RedisCacheFieldTypeEnum.LIST)
    private List<BoundaryCityInsideDto> cityFlowList;
}
