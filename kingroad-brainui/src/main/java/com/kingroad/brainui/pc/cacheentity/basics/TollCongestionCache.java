package com.kingroad.brainui.pc.cacheentity.basics;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "拥堵收费站-新")
@RedisCacheData("CACHE_TOLL_CONGESTION")
public class TollCongestionCache {

    @ApiModelProperty("事件ID")
    @RedisCacheField("eventId")
    private String eventId;

    @ApiModelProperty("收费站编码")
    @RedisCacheField("tollCode")
    private String tollCode;

    @ApiModelProperty("收费站名称")
    @RedisCacheField("tollName")
    private String tollName;

    @ApiModelProperty("拥堵距离km")
    @RedisCacheField("congestLength")
    private String congestLength;

    @ApiModelProperty("拥堵持续时间min")
    @RedisCacheField("congestDuration")
    private String congestDuration;

    @ApiModelProperty("最大拥堵长度")
    @RedisCacheField("maxCongestLength")
    private String maxCongestLength;

    @ApiModelProperty("开始时间（时间戳）")
    @RedisCacheField("startTime")
    private String startTime;

    @ApiModelProperty("结束时间（时间戳）")
    @RedisCacheField("endTime")
    private String endTime;

    @ApiModelProperty("出入口信息(1-入口, 2-出口)")
    @RedisCacheField("inOut")
    private String inOut;

    @ApiModelProperty("收费站拥堵状态(1-轻微, 2-一般, 3-严重, 4-特别严重, 5-重大)")
    @RedisCacheField("state")
    private String state;

    @ApiModelProperty("高速方向")
    @RedisCacheField("directionDesc")
    private String directionDesc;
}
