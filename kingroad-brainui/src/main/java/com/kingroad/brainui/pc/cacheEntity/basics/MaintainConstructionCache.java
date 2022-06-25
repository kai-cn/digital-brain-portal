package com.kingroad.brainui.pc.cacheEntity.basics;

import com.kingroad.brainui.pc.cacheEntity.basics.inside.MaintenanceTypeDetail;
import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
@ApiModel(description = "养护施工")
@RedisCacheData("CACHE_MAINTAIN_CONSTRUCTION")
public class MaintainConstructionCache {

    @ApiModelProperty("总数")
    @RedisCacheField(value = "totalNums")
    private Integer totalNums;

    @ApiModelProperty("维修分类集合")
    @RedisCacheField(value = "maintenanceType", type = RedisCacheFieldTypeEnum.LIST)
    private List<MaintenanceTypeDetail> maintenanceType;
}
