package com.kingroad.brainui.pc.cacheEntity.basics.inside;

import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

/**
 * MaintainSiteTypeDto
 * 严重故障详情站点分类
 *
 * @author lew
 * @date 2022-06-30 10:53
 */
@Getter
@Setter
public class MaintainSiteTypeDto {

    @ApiModelProperty("站点类型名称")
    @RedisCacheField(value = "typeName")
    private String typeName;

    @ApiModelProperty("站点类型")
    @RedisCacheField(value = "typeCode")
    private String typeCode;

    @ApiModelProperty("站点名称")
    @RedisCacheField(value = "siteName")
    private String siteName;

    @ApiModelProperty("管理中心名称")
    @RedisCacheField(value = "orgName")
    private String orgName;

    @ApiModelProperty("故障数")
    @RedisCacheField(value = "failures")
    private String failures;

    @ApiModelProperty("排名")
    private Integer rank;

}
