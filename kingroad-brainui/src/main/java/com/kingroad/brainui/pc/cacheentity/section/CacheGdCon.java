package com.kingroad.brainui.pc.cacheentity.section;

import com.kingroad.brainui.pc.cacheentity.section.inside.GdLatlngInsideDto;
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
@ApiModel(description = "高德交通事件")
@RedisCacheData("CACHE_GD_CON")
public class CacheGdCon {

    @ApiModelProperty("事件标题")
    @RedisCacheField("brief")
    private String brief;

    @ApiModelProperty("事件ID")
    @RedisCacheField("eventId")
    private String eventId;

    @ApiModelProperty("是否⾼速1-是0-否")
    @RedisCacheField("expressway")
    private String expressway;

    @ApiModelProperty("84经度")
    @RedisCacheField("lng")
    private String lng;

    @ApiModelProperty("发布⽅名称")
    @RedisCacheField("nickName")
    private String nickName;

    @ApiModelProperty("事件最后更新时间")
    @RedisCacheField("updateTime")
    private String updateTime;

    @ApiModelProperty("事件类型码,2:畅通,3:缓⾏,4:拥堵,5:堵塞,101:⼀般交通事故,102:严重交通事故,103:故障⻋,201:道路施⼯等")
    @RedisCacheField("eventType")
    private String eventType;

    @ApiModelProperty("数据源编号")
    @RedisCacheField("source")
    private String source;

    @ApiModelProperty("是否权威发布0-官⽅1-权威2-UGC")
    @RedisCacheField("offcial")
    private String offcial;

    @ApiModelProperty("道路IDS")
    @RedisCacheField("roadIds")
    private String roadIds;

    @ApiModelProperty("事件图⽚链接")
    @RedisCacheField("picture")
    private String picture;

    @ApiModelProperty("道路名称")
    @RedisCacheField("roadName")
    private String roadName;

    @ApiModelProperty("事件描述")
    @RedisCacheField("eventDesc")
    private String eventDesc;

    @ApiModelProperty("城市⾏政区划代码")
    @RedisCacheField("adCode")
    private String adCode;

    @ApiModelProperty("事件开始时间")
    @RedisCacheField("startTime")
    private String startTime;

    @ApiModelProperty("事件预计结束时间")
    @RedisCacheField("endTime")
    private String endTime;

    @ApiModelProperty("84经纬度列表")
    @RedisCacheField(value = "lineMaps",type = RedisCacheFieldTypeEnum.LIST)
    private List<GdLatlngInsideDto> lineMaps;

    @ApiModelProperty("84纬度")
    @RedisCacheField("lat")
    private String lat;

    @ApiModelProperty("所属管理中心机构编码")
    @RedisCacheField("orgCode")
    private String orgCode;

    @ApiModelProperty("所属机构名称")
    @RedisCacheField("orgName")
    private String orgName;
}
