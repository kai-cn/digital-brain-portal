package com.kingroad.brainui.pc.cacheentity.basics.inside;

import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author zzj
 * @className AssetCategoryDto
 * @description
 * @date 2023/9/15 11:35
 **/
@Data
@ApiModel("资产类别")
public class AssetCategoryDto {

    @ApiModelProperty("系统名称")
    @RedisCacheField(value = "name")
    private String name;

    @ApiModelProperty("系统数据总量")
    @RedisCacheField(value = "dataTotal")
    private Long dataTotal;

}
