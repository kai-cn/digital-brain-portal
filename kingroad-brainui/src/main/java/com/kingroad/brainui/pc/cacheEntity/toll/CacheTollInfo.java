package com.kingroad.brainui.pc.cacheEntity.toll;

import com.kingroad.brainui.pc.tollAge.dto.TollDto;
import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
@ApiModel(description = "收费站信息")
@RedisCacheData("CACHE_TOLL_INFO")
public class CacheTollInfo {

    @ApiModelProperty("所属路段名称")
    @RedisCacheField(value = "SECTION_NAME", type = RedisCacheFieldTypeEnum.FIELD)
    private String sectionName;

    @ApiModelProperty("收费站编号")
    @RedisCacheField(value = "TOLLGATE_CODE", type = RedisCacheFieldTypeEnum.FIELD)
    private String tollgateCode;

    @ApiModelProperty("右摄像头类型")
    @RedisCacheField(value = "RIGHT_VIDEO_TYPE", type = RedisCacheFieldTypeEnum.FIELD)
    private String rightVideoType;

    @ApiModelProperty("所属路段编码")
    @RedisCacheField(value = "STATION_CODE", type = RedisCacheFieldTypeEnum.FIELD)
    private String stationCode;

    @ApiModelProperty("车道数量")
    @RedisCacheField(value = "LANCOUNT", type = RedisCacheFieldTypeEnum.FIELD)
    private String laneCount;

    @ApiModelProperty("出口车道关闭数量")
    @RedisCacheField(value = "OUT_LANE_CLOSE_NUMBER", type = RedisCacheFieldTypeEnum.FIELD)
    private String outLaneCloseNumber;

    @ApiModelProperty("入口车道开启数量")
    @RedisCacheField(value = "IN_LANE_OPEN_NUMBER", type = RedisCacheFieldTypeEnum.FIELD)
    private String inLaneOpenNumber;

    @ApiModelProperty("出口车道开启数量")
    @RedisCacheField(value = "OUT_LANE_OPEN_NUMBER", type = RedisCacheFieldTypeEnum.FIELD)
    private String outLaneOpenNumber;

    @ApiModelProperty("入口车道土建数量")
    @RedisCacheField(value = "IN_LANE_TJ_NUMBER", type = RedisCacheFieldTypeEnum.FIELD)
    private String inLaneTJNumber;

    @ApiModelProperty("出口车道土建数量")
    @RedisCacheField(value = "OUT_LANE_TJ_NUMBER", type = RedisCacheFieldTypeEnum.FIELD)
    private String outLaneTJNumber;

    @ApiModelProperty("左摄像头url")
    @RedisCacheField(value = "LEFT_VIDEO_URL", type = RedisCacheFieldTypeEnum.FIELD)
    private String leftVideoUrl;

    @ApiModelProperty("收费站名称")
    @RedisCacheField(value = "TOLLGATE_NAME", type = RedisCacheFieldTypeEnum.FIELD)
    private String tollgateName;

    @ApiModelProperty("右摄像头url")
    @RedisCacheField(value = "RIGHT_VIDEO_URL", type = RedisCacheFieldTypeEnum.FIELD)
    private String rightVideoUrl;

    @ApiModelProperty("左摄像头类型")
    @RedisCacheField(value = "LEFT_VIDEO_TYPE", type = RedisCacheFieldTypeEnum.FIELD)
    private String leftVideoType;

    @ApiModelProperty("入口车道关闭数量")
    @RedisCacheField(value = "IN_LANE_CLOSE_NUMBER", type = RedisCacheFieldTypeEnum.FIELD)
    private String inLaneCloseNumber;

    @ApiModelProperty("所属管理中心机构编码")
    @RedisCacheField(value = "SECTION_CODE", type = RedisCacheFieldTypeEnum.FIELD)
    private String sectionCode;

    @ApiModelProperty("管理中心名称")
    @RedisCacheField(value = "SECTION_NAME", type = RedisCacheFieldTypeEnum.FIELD)
    private String orgName;

    @ApiModelProperty("封闭持续时间")
    @RedisCacheField(value = "DURATION", type = RedisCacheFieldTypeEnum.FIELD)
    private String duration;
}
