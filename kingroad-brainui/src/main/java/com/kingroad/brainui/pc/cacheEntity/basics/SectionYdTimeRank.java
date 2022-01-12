package com.kingroad.brainui.pc.cacheEntity.basics;

import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @Author: jiaokunpeng
 * @Date: 2021/12/15 09:15
 */
@Data
@ApiModel(description = "百度拥堵路段排名")
@RedisCacheData("SECTION_YD_TIME_RANK")
public class SectionYdTimeRank {

    @ApiModelProperty("路线编码")
    @RedisCacheField("roadCode")
    private String roadCode;

    @ApiModelProperty("路线名称")
    @RedisCacheField("roadName")
    private String roadName;

    @ApiModelProperty("起始桩号")
    @RedisCacheField("startPileNo")
    private Double startPileNo;

    @ApiModelProperty("终点桩号")
    @RedisCacheField("endPileNo")
    private Double endPileNo;

    @ApiModelProperty("路段名称")
    @RedisCacheField("sectionName")
    private String sectionName;

    @ApiModelProperty("路段编码")
    @RedisCacheField("sectionCode")
    private String sectionCode;

    @ApiModelProperty("今日拥堵总时长/分钟")
    @RedisCacheField("duration")
    private BigDecimal duration;

    @ApiModelProperty("今日拥堵总时长[1.30 1小时30分钟]")
    private String durationString;

    @ApiModelProperty("当前拥堵时长排名")
    @RedisCacheField("rank")
    private Integer rank;
}
