package com.kingroad.brainui.pc.cacheEntity.business;

import com.kingroad.brainui.pc.cacheEntity.business.inside.ConstructManageDto;
import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "新建管工程实体类")
@RedisCacheData("CACHE_CONSTRUCT_MANAGE")
public class CacheNewConstructManage {

    @ApiModelProperty("总里程")
    @RedisCacheField(value = "totalMileage", type = RedisCacheFieldTypeEnum.FIELD)
    private String totalMileage;

    @ApiModelProperty("拟建项目")
    @RedisCacheField(value = "proposeConstruct", type = RedisCacheFieldTypeEnum.OBJECT)
    private ConstructManageDto proposeConstruct;

    @ApiModelProperty("在建项目")
    @RedisCacheField(value = "underConstruct", type = RedisCacheFieldTypeEnum.OBJECT)
    private ConstructManageDto underConstruct;
}
