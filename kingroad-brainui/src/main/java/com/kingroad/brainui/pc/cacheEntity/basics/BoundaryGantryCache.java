package com.kingroad.brainui.pc.cacheEntity.basics;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @Author: jiaokunpeng
 * @Date: 2021/12/15 09:15
 */
@Data
@ApiModel(description = "省界与省界门架对应关系")
@RedisCacheData("BOUNDARY_GANTRY_CACHE")
public class BoundaryGantryCache {

    @ApiModelProperty("省界名称")
    @RedisCacheField("gantryAliasName")
    private String gantryAliasName;

    @ApiModelProperty("管理中心名称")
    @RedisCacheField("orgName")
    private String orgName;

    @ApiModelProperty("省界门架名称")
    @RedisCacheField("gantryName")
    private String gantryName;

    @ApiModelProperty("省界门架类型")
    @RedisCacheField("gantryType")
    private String gantryType;

    @ApiModelProperty("主键")
    @RedisCacheField("id")
    private String id;

    @ApiModelProperty("管理中心简称")
    @RedisCacheField("orgShortName")
    private String orgShortName;
}
