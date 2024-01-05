package com.kingroad.brainui.pc.cacheentity.basics;

import com.alibaba.fastjson.JSONObject;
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
@ApiModel(description = "百度拥堵收费站")
@RedisCacheData("CACHE_TOLL_YD_BD")
public class TollYdBdCache {

    @ApiModelProperty("道路link状态详情")
    @RedisCacheField("linkStates")
    private JSONObject linkStates;

    @ApiModelProperty("事件ID")
    @RedisCacheField("eventId")
    private String eventId;

    @ApiModelProperty("站点类型")
    @RedisCacheField("stationType")
    private String stationType;

    @ApiModelProperty("站点组ID")
    @RedisCacheField("groupId")
    private String groupId;

    @ApiModelProperty("疏导建议")
    @RedisCacheField("diversionAdvice")
    private String diversionAdvice;

    @ApiModelProperty("道路方向")
    @RedisCacheField("directionName")
    private String directionName;

    @ApiModelProperty("速度")
    @RedisCacheField("speed")
    private String speed;

    @ApiModelProperty("道路名称")
    @RedisCacheField("roadName")
    private String roadName;

    @ApiModelProperty("拥堵指数")
    @RedisCacheField("congestIndex")
    private String congestIndex;

    @ApiModelProperty("拥堵持续时间")
    @RedisCacheField("duration")
    private String duration;

    @ApiModelProperty("责任辖区")
    @RedisCacheField("congestArea")
    private String congestArea;

    @ApiModelProperty("预警描述")
    @RedisCacheField("alarmDescription")
    private String alarmDescription;

    @ApiModelProperty("站点组名称")
    @RedisCacheField("groupName")
    private String groupName;

    @ApiModelProperty("站点组类型")
    @RedisCacheField("groupStationType")
    private String groupStationType;

    @ApiModelProperty("站点出入口信息")
    @RedisCacheField("inOut")
    private String inOut;

    @ApiModelProperty("拥堵长度")
    @RedisCacheField("congestLength")
    private String congestLength;

    @ApiModelProperty("拥堵变化情况")
    @RedisCacheField("continueCongestStatus")
    private String continueCongestStatus;

    @ApiModelProperty("拥堵开始时间")
    @RedisCacheField("startTime")
    private String startTime;

    @ApiModelProperty("站点编码")
    @RedisCacheField("tollCode")
    private String tollCode;

    @ApiModelProperty("站点名称")
    @RedisCacheField("stationName")
    private String stationName;

    @ApiModelProperty("站点坐标")
    @RedisCacheField("location")
    private String location;

    @ApiModelProperty("拥堵类型")
    @RedisCacheField("congestType")
    private String congestType;

    @ApiModelProperty("辖区ID")
    @RedisCacheField("nodeId")
    private String nodeId;

    @ApiModelProperty("站点开通关闭情况")
    @RedisCacheField("onOff")
    private String onOff;
}
