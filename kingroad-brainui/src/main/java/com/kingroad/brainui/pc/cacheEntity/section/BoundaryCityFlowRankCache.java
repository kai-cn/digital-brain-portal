package com.kingroad.brainui.pc.cacheEntity.section;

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
@ApiModel(description = "省界/地市流量排名")
@RedisCacheData("BOUNDARY_CITY_FLOW_RANK_CACHE")
public class BoundaryCityFlowRankCache {

    /**固定的键*/
    /**省界流量*/
    private static String boundaryFlowList = "boundaryFlowList";
    /**地市流量*/
    private static String cityFlowList = "cityFlowList";

    @ApiModelProperty("省界名称")
    @RedisCacheField("total")
    private String name;

    @ApiModelProperty("总流量")
    @RedisCacheField("firstNum")
    private String flowCount;

    @ApiModelProperty("出口流量")
    @RedisCacheField("sectionCode")
    private String sectionCode;

    @ApiModelProperty("入口流量")
    @RedisCacheField("flowIn")
    private String flowIn;

    @ApiModelProperty("总流量排名")
    @RedisCacheField("rank")
    private String rank;
}
