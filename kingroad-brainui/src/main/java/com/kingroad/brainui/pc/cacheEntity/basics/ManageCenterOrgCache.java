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
@ApiModel(description = "管理中心")
@RedisCacheData("MANAGE_CENTER_ORG_CACHE")
public class ManageCenterOrgCache {

    @ApiModelProperty("机构名称")
    @RedisCacheField("orgName")
    private String orgName;

    @ApiModelProperty("机构编码")
    @RedisCacheField("orgCode")
    private String orgCode;

    @ApiModelProperty("机构简称")
    @RedisCacheField("orgShortName")
    private String orgShortName;

    @ApiModelProperty("机构排序")
    @RedisCacheField("orgSequence")
    private String orgSequence;

    @ApiModelProperty("排序[底部数据管理中心排序]")
    @RedisCacheField("orgSort")
    private String orgSort;
}
