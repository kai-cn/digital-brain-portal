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
@ApiModel(description = "百度拥堵路段")
@RedisCacheData("BD_YD_CACHE")
public class BdYdCache {

    @ApiModelProperty("辖区展示名称")
    @RedisCacheField("nodeName")
    private String nodeName;

    @ApiModelProperty("拥堵事件位置语义化描述")
    @RedisCacheField("semantic")
    private String semantic;

    @ApiModelProperty("拥堵末端描述")
    @RedisCacheField("congestTailDesc")
    private String congestTailDesc;

    @ApiModelProperty("拥堵源坐标")
    @RedisCacheField("congestSourceLoc")
    private String congestSourceLoc;

    @ApiModelProperty("拥堵类型，1-高疑似事件拥堵 2-异常拥堵，3-常规拥堵")
    @RedisCacheField("eventSource")
    private String eventSource;

    @ApiModelProperty("道路名称")
    @RedisCacheField("roadName")
    private String roadName;

    @ApiModelProperty("平均速度km/h")
    @RedisCacheField("speed")
    private String speed;

    @ApiModelProperty("拥堵持续时间min")
    @RedisCacheField("congestDuration")
    private String congestDuration;

    @ApiModelProperty("拥堵影响辖区code，多个辖区以”,”分隔")
    @RedisCacheField("congestAffectAreaCode")
    private String congestAffectAreaCode;

    @ApiModelProperty("绑定UGC事件类型，-1为无绑定的UGC事件，其他值为事件类型 101拥堵、102交通事故、105故障车、405积水、401大雾、403结冰、404积雪、110施工、103交通管制、107危险")
    @RedisCacheField("iconType")
    private String iconType;

    @ApiModelProperty("处理状态")
    @RedisCacheField("handleStatus")
    private String handleStatus;

    @ApiModelProperty("开始时间（时间戳）")
    @RedisCacheField("startTime")
    private String startTime;

    @ApiModelProperty("道路方向")
    @RedisCacheField("direction")
    private String direction;

    @ApiModelProperty("拥堵影响辖区")
    @RedisCacheField("congestAffectArea")
    private String congestAffectArea;

    @ApiModelProperty("link的拥堵状态(依次对于的拥堵等级为1-4，同一段用“,”分割，多段用;分割，务必排序)")
    @RedisCacheField("linkStates")
    private JSONObject linkStates;

    @ApiModelProperty("事件ID")
    @RedisCacheField("eventId")
    private String eventId;

    @ApiModelProperty("拥堵源区域code")
    @RedisCacheField("congestSourceAreaCode")
    private String congestSourceAreaCode;

    @ApiModelProperty("额外状态信息")
    @RedisCacheField("extraEventStatus")
    private String extraEventStatus;

    @ApiModelProperty("拥堵指数")
    @RedisCacheField("congestIndex")
    private String congestIndex;

    @ApiModelProperty("道路类型")
    @RedisCacheField("roadType")
    private String roadType;

    @ApiModelProperty("是否异常 1-异常 2-非异常")
    @RedisCacheField("abnormal")
    private String abnormal;

    @ApiModelProperty("拥堵源描述")
    @RedisCacheField("congestSourceDesc")
    private String congestSourceDesc;

    @ApiModelProperty("拥堵源区域")
    @RedisCacheField("congestSourceArea")
    private String congestSourceArea;

    @ApiModelProperty("拥堵距离km")
    @RedisCacheField("congestLength")
    private String congestLength;

    @ApiModelProperty("拥堵事件位置点坐标")
    @RedisCacheField("location")
    private String location;

    @ApiModelProperty("结束时间（时间戳）")
    @RedisCacheField("endTime")
    private String endTime;

    @ApiModelProperty("辖区ID")
    @RedisCacheField("nodeId")
    private String nodeId;
}
