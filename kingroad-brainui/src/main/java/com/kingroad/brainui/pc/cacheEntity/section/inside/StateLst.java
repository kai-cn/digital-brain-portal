package com.kingroad.brainui.pc.cacheEntity.section.inside;

import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * @Author: jiaokunpeng
 * @Date: 2021/12/17 9:49
 * @Description: com.kingroad.brainui.pc.cacheEntity.section.inside
 * @version: 1.0
 */
@Data
@ApiModel(description = "高德拥堵道路link列表")
public class StateLst {

    @ApiModelProperty("要描述的section距离参考点的距离")
    @RedisCacheField("offset")
    private String offset;

    @ApiModelProperty("Link⻓度")
    @RedisCacheField("length")
    private String length;

    @ApiModelProperty("道路id")
    @RedisCacheField("roadId")
    private String roadId;

    @ApiModelProperty("道路拥堵唯一键")
    @RedisCacheField("gdYdId")
    private String gdYdId;

    @ApiModelProperty("道路名称")
    @RedisCacheField("roadName")
    private String roadName;

    @ApiModelProperty("速度，当前拥堵Link的平均速度")
    @RedisCacheField("speed")
    private String speed;

    @ApiModelProperty("Link终点,原始经纬度")
    @RedisCacheField("lastPoint")
    private String lastPoint;

    @ApiModelProperty("Link包裹矩形")
    @RedisCacheField("rect")
    private String rect;

    @ApiModelProperty("0:普通道路,1:轮渡航线,2:隧道,3:桥")
    @RedisCacheField("roadType")
    private String roadType;

    @ApiModelProperty("道路id")
    @RedisCacheField("linkId")
    private String linkId;

    @ApiModelProperty("Link起点,原始经纬度")
    @RedisCacheField("firstPoint")
    private String firstPoint;

    @ApiModelProperty("84经纬度列表")
    @RedisCacheField(value = "lonlats", type = RedisCacheFieldTypeEnum.LIST)
    private List<GdLatlngInsideDto> lonlats;

    @ApiModelProperty("更新时间")
    @RedisCacheField("createTime")
    private String createTime;

    @ApiModelProperty("道路类型：0    ⾼速公路1  国道2  省道3  县道4  乡公路5  县乡村内部道路6  主要⼤街、城市快速道7  主要道路48  次要道路9  普通道路10 ⾮导航道路")
    @RedisCacheField("linkType")
    private String linkType;

    @ApiModelProperty("唯一主键")
    @RedisCacheField("id")
    private String id;

    @ApiModelProperty("Link状态    2：缓⾏，3：拥堵 ，4：严重拥堵")
    @RedisCacheField("state")
    private String state;

    @ApiModelProperty("Link路形坐标串")
    @RedisCacheField("lngLats")
    private String lngLats;
}
