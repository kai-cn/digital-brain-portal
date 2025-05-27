package com.kingroad.brainui.pc.bigscreen.dto;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * MaintainBridgeInfo Description
 *
 * @author Alec
 * @date 2024-06-24 9:27
 */
@Data
@ApiModel(description = "桥梁基础信息")
@RedisCacheData("CACHE_SJZT_BRIDGE_INFO")
public class MaintainBridgeInfo {
    @ApiModelProperty("主键")
    private String keyCode;

    @ApiModelProperty("桥梁编号")
    @RedisCacheField("bridge_code")
    private String bridgeCode;

    @ApiModelProperty("桥梁名称")
    @RedisCacheField("bridge_name")
    private String bridgeName;

    @ApiModelProperty("管理中心名称")
    @RedisCacheField("org_name")
    private String orgName;

    @ApiModelProperty("路段编码")
    @RedisCacheField("section_code")
    private String sectionCode;

    @ApiModelProperty("路段")
    @RedisCacheField("section_name")
    private String sectionName;

    @ApiModelProperty("经度")
    @RedisCacheField("longitude")
    private String longitude;

    @ApiModelProperty("纬度")
    @RedisCacheField("latitude")
    private String latitude;

    @ApiModelProperty("路线名称")
    @RedisCacheField("road_name")
    private String roadName;

    @ApiModelProperty("中心桩号")
    @RedisCacheField("pile_no")
    private String pile;

    @ApiModelProperty("功能类型  98：主线桥、97：跨线桥、96：连接线桥、0：匝道")
    @RedisCacheField("type")
    private String functionType;

    @ApiModelProperty("跨径类型  1：特大桥，2：大桥，3：中桥，4：小桥")
    @RedisCacheField("span_type")
    private String spanType;

    @ApiModelProperty("桥梁分类 1：一类、2：二类、3：三类、4：四类、5：五类")
    @RedisCacheField("level")
    private String bridgeType;

    @ApiModelProperty("桥梁分类 1：一类、2：二类、3：三类、4：四类、5：五类")
    @RedisCacheField("level")
    private String level;

    @ApiModelProperty("桥梁全长")
    @RedisCacheField("len")
    private String bridgeLength;

    @ApiModelProperty("建成时间")
    @RedisCacheField("open_date")
    private String buildTime;

    @ApiModelProperty("设计荷载等级")
    @RedisCacheField("design_level")
    private String designLevel;

    @ApiModelProperty("检查年月")
    @RedisCacheField("check_date")
    private String checkTime;

    @ApiModelProperty("检查周期")
    @RedisCacheField("check_type")
    private String checkCycle;

    @ApiModelProperty("全桥评定等级")
    @RedisCacheField("bridge_grade")
    private String rating;

    @ApiModelProperty("桥面系等级")
    @RedisCacheField("up_grade")
    private String bridgeFloorLevel;

    @ApiModelProperty("上部结构等级")
    @RedisCacheField("down_grade")
    private String superstructureLevel;

    @ApiModelProperty("下部结构等级")
    @RedisCacheField("deck_grade")
    private String substructureLevel;

    @RedisCacheField("frontal_pic")
    private String bridgePicString;

    @RedisCacheField("left_facade_pic")
    private String rightPicString;

    @ApiModelProperty("桥梁图片，数组")
    private String[] bridgePic;
}
