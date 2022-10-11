package com.kingroad.brainui.pc.cacheEntity.basics;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "管理中心收费站/门架总数")
@RedisCacheData("CACHE_ORG_TOLL_GANTRY_COUNT")
public class OrgTollGantryCountCache {

    @ApiModelProperty("管理中心名")
    @RedisCacheField(value = "orgName", type = RedisCacheFieldTypeEnum.FIELD)
    private String orgName;

    @ApiModelProperty("管理中心编码")
    @RedisCacheField(value = "orgCode", type = RedisCacheFieldTypeEnum.FIELD)
    private String orgCode;

    @ApiModelProperty("收费站车道数")
    @RedisCacheField(value = "laneCount", type = RedisCacheFieldTypeEnum.FIELD)
    private String tollCount;

    @ApiModelProperty("门架数")
    @RedisCacheField(value = "gantryCount", type = RedisCacheFieldTypeEnum.FIELD)
    private String gantryCount;
}
