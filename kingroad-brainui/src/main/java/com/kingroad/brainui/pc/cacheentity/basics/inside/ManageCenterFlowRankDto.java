package com.kingroad.brainui.pc.cacheentity.basics.inside;

import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author yangfu
 * @date 2022/4/19 9:44
 **/
@Data
@ApiModel("中心流量排名")
public class ManageCenterFlowRankDto {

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
