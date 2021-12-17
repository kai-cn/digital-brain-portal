package com.kingroad.brainui.pc.cacheEntity.section;

import com.kingroad.brainui.pc.cacheEntity.section.inside.GdLatlngInsideDto;
import com.kingroad.brainui.pc.cacheEntity.section.inside.StateLst;
import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * @Author: jiaokunpeng
 * @Date: 2021/12/15 09:15
 */
@Data
@ApiModel(description = "高德路线拥堵（以百度为主）")
@RedisCacheData("CACHE_GD_YD")
public class CacheGdYd {

    @ApiModelProperty("原始经纬度")
    @RedisCacheField("initStartPoint")
    private String initStartPoint;

    @ApiModelProperty("拥堵趋势: 1.拥堵  2.趋向严重  3.趋向疏通")
    @RedisCacheField("trend")
    private String trend;

    @ApiModelProperty("拥堵信息id")
    @RedisCacheField("congestionId")
    private String congestionId;

    @ApiModelProperty("可靠性")
    @RedisCacheField("reliability")
    private String reliability;

    @ApiModelProperty("道路名称")
    @RedisCacheField("roadName")
    private String roadName;

    @ApiModelProperty("道路平均速度")
    @RedisCacheField("speed")
    private String speed;

    @ApiModelProperty("批次时间，拥堵数据计算时间")
    @RedisCacheField("batchTime")
    private String batchTime;

    @ApiModelProperty("城市代码")
    @RedisCacheField("citycode")
    private String citycode;

    @ApiModelProperty("角度")
    @RedisCacheField("angle")
    private String angle;

    @ApiModelProperty("拥堵业务唯一键")
    @RedisCacheField("id")
    private String id;

    @ApiModelProperty("道路拥堵状态 2：缓⾏，3：拥堵 ，4：严重拥堵")
    @RedisCacheField("state")
    private String state;

    @ApiModelProperty("方向")
    @RedisCacheField("direction")
    private String direction;

    @ApiModelProperty("拥堵持续时间")
    @RedisCacheField("durationMin")
    private String durationMin;

    @ApiModelProperty("⽆意义")
    @RedisCacheField("tailIndex")
    private String tailIndex;

    @ApiModelProperty("initStartAddr")
    @RedisCacheField("initStartAddr")
    private String initStartAddr;

    @ApiModelProperty("startAddress")
    @RedisCacheField("startAddress")
    private String startAddress;

    @ApiModelProperty("中心经纬度")
    @RedisCacheField("centerPointWkt")
    private String centerPointWkt;

    @ApiModelProperty("拥堵概率")
    @RedisCacheField("congestRate")
    private String congestRate;

    @ApiModelProperty("起始经纬度")
    @RedisCacheField("startPoint")
    private String startPoint;

    @ApiModelProperty("abnormalStartTime")
    @RedisCacheField("abnormalStartTime")
    private String abnormalStartTime;

    @ApiModelProperty("maxDistance")
    @RedisCacheField("maxDistance")
    private String maxDistance;

    @ApiModelProperty("道路link列表")
    @RedisCacheField(value = "stateLst", type = RedisCacheFieldTypeEnum.LIST)
    private List<StateLst> stateLst;

    @ApiModelProperty("道路名称")
    @RedisCacheField("headIndex")
    private String headIndex;

    @ApiModelProperty("结束经纬度")
    @RedisCacheField("endPoint")
    private String endPoint;

    @ApiModelProperty("0：普通道路，1：轮渡航线 ，2：隧道，3：桥")
    @RedisCacheField("roadType")
    private String roadType;

    @ApiModelProperty("更新时间")
    @RedisCacheField("createTime")
    private String createTime;

    @ApiModelProperty("true")
    @RedisCacheField("publish")
    private String publish;

    @ApiModelProperty("拥堵报出时间")
    @RedisCacheField("initTime")
    private String initTime;

    @ApiModelProperty("G45大广高速K3038")
    @RedisCacheField("endAddress")
    private String endAddress;

    @ApiModelProperty("所属管理中心机构编码")
    @RedisCacheField("orgCode")
    private String orgCode;

    @ApiModelProperty("所属机构名称")
    @RedisCacheField("orgName")
    private String orgName;

}
