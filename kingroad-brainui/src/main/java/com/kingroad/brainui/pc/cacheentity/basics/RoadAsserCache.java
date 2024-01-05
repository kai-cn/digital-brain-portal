package com.kingroad.brainui.pc.cacheentity.basics;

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
@ApiModel(description = "公路资产信息")
@RedisCacheData("ROAD_ASSER_CACHE")
public class RoadAsserCache {

    @ApiModelProperty("集团公里数")
    @RedisCacheField("groupMileage")
    private String groupMileage;

    @ApiModelProperty("江西省公里数")
    @RedisCacheField("provinceMileage")
    private String provinceMileage;

    @ApiModelProperty("占比")
    @RedisCacheField("account")
    private String account;

    @ApiModelProperty("桥梁数")
    @RedisCacheField("bridgeNum")
    private String bridgeNum;

    @ApiModelProperty("隧道数")
    @RedisCacheField("tunnelNum")
    private String tunnelNum;

    @ApiModelProperty("服务区对数")
    @RedisCacheField("serviceNum")
    private String serviceNum;

    @ApiModelProperty("收费站个数")
    @RedisCacheField("tollStateNum")
    private String tollStateNum;
}
