package com.kingroad.brainui.pc.cacheEntity.business;

import com.kingroad.brainui.pc.cacheEntity.business.inside.ConstructManageDto;
import com.kingroad.brainui.pc.cacheEntity.business.inside.UnderConstructCountDto;
import com.kingroad.brainui.pc.cacheEntity.business.inside.UnderConstructMileageDto;
import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author yf
 * @date 2022/04/13
 */
@Data
@ApiModel(description = "新建管工程实体类")
@RedisCacheData("CACHE_CONSTRUCT_MANAGE")
public class CacheNewConstructManage {

    @ApiModelProperty("在建项目数")
    @RedisCacheField(value = "underConstructCount", type = RedisCacheFieldTypeEnum.OBJECT)
    private UnderConstructCountDto underConstructCount;

    @ApiModelProperty("拟建项目数")
    @RedisCacheField(value = "proposeConstructCount", type = RedisCacheFieldTypeEnum.OBJECT)
    private UnderConstructCountDto proposeConstructCount;

    @ApiModelProperty("在建项目里程数")
    @RedisCacheField(value = "underConstructMileage", type = RedisCacheFieldTypeEnum.OBJECT)
    private UnderConstructMileageDto underConstructMileage;

    @ApiModelProperty("总里程数")
    @RedisCacheField("totalMileage")
    private String totalMileage;
}
