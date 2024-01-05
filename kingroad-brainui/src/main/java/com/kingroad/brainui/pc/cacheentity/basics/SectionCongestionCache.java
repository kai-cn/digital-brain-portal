package com.kingroad.brainui.pc.cacheentity.basics;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

@Data
@ApiModel(description = "拥堵路段-新")
@RedisCacheData("CACHE_SECTION_CONGESTION")
public class SectionCongestionCache {

    @ApiModelProperty("路线编码")
    @RedisCacheField("roadCode")
    private String roadCode;

    @ApiModelProperty("路线名称")
    @RedisCacheField("roadName")
    private String roadName;

    @ApiModelProperty("路段编码")
    @RedisCacheField("sectionCode")
    private String sectionCode;

    @ApiModelProperty("路段名称")
    @RedisCacheField("sectionName")
    private String sectionName;

    @ApiModelProperty("拥堵距离km")
    @RedisCacheField("congestLength")
    private String congestLength;

    @ApiModelProperty("拥堵持续时间min")
    @RedisCacheField("congestDuration")
    private BigDecimal duration;

    @ApiModelProperty("今日拥堵总时长[1.30 1小时30分钟]")
    private String durationString;

    @ApiModelProperty("平均速度km/h")
    @RedisCacheField("speed")
    private String speed;

    @ApiModelProperty("最大拥堵长度")
    @RedisCacheField("maxCongestLength")
    private String maxCongestLength;

    @ApiModelProperty("起始桩号")
    @RedisCacheField("startPileNo")
    private String startPileNo;

    @ApiModelProperty("终点桩号")
    @RedisCacheField("endPileNo")
    private String endPileNo;

    @ApiModelProperty("开始时间")
    @RedisCacheField("startTime")
    private String startTime;

    @ApiModelProperty("结束时间")
    @RedisCacheField("endTime")
    private String endTime;

    @ApiModelProperty("拥堵起点")
    @RedisCacheField("startAddress")
    private String startAddress;

    @ApiModelProperty("拥堵终点")
    @RedisCacheField("endAddress")
    private String endAddress;

    @ApiModelProperty("方向(0-上行, 1-下行)")
    @RedisCacheField("direction")
    private String direction;

    @ApiModelProperty("拥堵经纬度信息")
    @RedisCacheField("lonlats")
    private String lonlats;

    @ApiModelProperty("拥堵趋势(1-拥堵, 2-趋向严重, 3-趋向疏通)")
    @RedisCacheField("trend")
    private String trend;
}
