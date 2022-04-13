package com.kingroad.brainui.pc.cacheEntity.basics;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "中心流量排名")
@RedisCacheData("MANAGE_CENTER_FLOW_RANK_CACHE")
public class ManageCenterFlowRankCache {

    @ApiModelProperty("管理中心编码")
    @RedisCacheField("orgCode")
    private String orgCode;

    @ApiModelProperty("管理中心名称")
    @RedisCacheField("orgName")
    private String orgName;

    @ApiModelProperty("总流量")
    @RedisCacheField("flowCount")
    private String flowCount;

    @ApiModelProperty("出口流量")
    @RedisCacheField("flowOut")
    private String flowOut;

    @ApiModelProperty("入口流量")
    @RedisCacheField("flowIn")
    private String flowIn;

    @ApiModelProperty("总流量排名")
    @RedisCacheField("rank")
    private Integer rank;
}
