package com.kingroad.brainui.pc.cacheEntity.business;

import com.kingroad.brainui.pc.cacheEntity.business.inside.MaintenanceOperationDto;
import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
@ApiModel(description = "养护详细信息")
@RedisCacheData("CACHE_MAINTAIN_DETAIL")
public class CacheMaintainDetail {

    @ApiModelProperty("维修作业点")
    @RedisCacheField(value = "maintenanceOperation", type = RedisCacheFieldTypeEnum.LIST)
    private List<MaintenanceOperationDto> maintenanceOperation;
}
