package com.kingroad.brainui.pc.cacheentity.basics;

import com.kingroad.brainui.pc.cacheentity.basics.inside.PlanTypeDto;
import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
@ApiModel(description = "养护方案金额分布")
@RedisCacheData("CACHE_MAINTAIN_PLAN")
public class MaintainPlanCache {

    @ApiModelProperty("分布方案")
    @RedisCacheField(value = "planType", type = RedisCacheFieldTypeEnum.LIST)
    private List<PlanTypeDto> planType;

    @ApiModelProperty("组织方案")
    @RedisCacheField(value = "orgType", type = RedisCacheFieldTypeEnum.LIST)
    private List<PlanTypeDto> orgType;

    @RedisCacheField(value = "total", type = RedisCacheFieldTypeEnum.FIELD)
    private BigDecimal total;
}
