package com.kingroad.brainui.pc.cacheEntity.basics.inside;

import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;

/**
 * TypeDto Description
 *
 * @author 59986
 * @date 2022-06-27 10:22
 */
@ApiModel("分类缓存实体")
@Getter
@Setter
public class TypeDto {

    @ApiModelProperty("分类")
    @RedisCacheField("typeName")
    private String typeName;

    @ApiModelProperty("数量")
    @RedisCacheField("nums")
    private String nums;

}
