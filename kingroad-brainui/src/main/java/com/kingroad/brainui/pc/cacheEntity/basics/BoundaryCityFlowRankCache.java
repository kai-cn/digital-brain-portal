package com.kingroad.brainui.pc.cacheEntity.basics;

import com.kingroad.brainui.pc.cacheEntity.basics.inside.BoundaryFlowDto;
import com.kingroad.brainui.pc.cacheEntity.basics.inside.CityFlowDto;
import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
@ApiModel(description = "省界/地市流量排名(路网动态)")
@RedisCacheData("BOUNDARY_CITY_FLOW_RANK_CACHE")
public class BoundaryCityFlowRankCache {

    @ApiModelProperty("省界")
    @RedisCacheField(value = "boundaryFlowList", type = RedisCacheFieldTypeEnum.LIST)
    private List<BoundaryFlowDto> boundaryFlowList;

    @ApiModelProperty("地市")
    @RedisCacheField(value = "cityFlowList", type = RedisCacheFieldTypeEnum.LIST)
    private List<CityFlowDto> cityFlowList;
}
