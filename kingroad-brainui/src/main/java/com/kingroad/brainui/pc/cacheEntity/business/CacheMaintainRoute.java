package com.kingroad.brainui.pc.cacheEntity.business;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "养护巡查路段")
@RedisCacheData("CACHE_MAINTAIN_ROUTE")
public class CacheMaintainRoute {

    @ApiModelProperty("路线代码  0:未巡查,1:已巡查")
    @RedisCacheField("roadCode")
    private String roadCode;
}
