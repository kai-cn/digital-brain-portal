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
    private String SECTION_NAME;

    @ApiModelProperty("收费站编号")
    @RedisCacheField(value = "TOLLGATE_CODE", type = RedisCacheFieldTypeEnum.FIELD)
    private String TOLLGATE_CODE;

    @ApiModelProperty("右摄像头类型")
    @RedisCacheField(value = "RIGHT_VIDEO_TYPE", type = RedisCacheFieldTypeEnum.FIELD)
    private String RIGHT_VIDEO_TYPE;

    @ApiModelProperty("所属路段编码")
    @RedisCacheField(value = "STATION_CODE", type = RedisCacheFieldTypeEnum.FIELD)
    private String STATION_CODE;

    @ApiModelProperty("车道数量")
    @RedisCacheField(value = "LANECOUNT", type = RedisCacheFieldTypeEnum.FIELD)
    private String LANECOUNT;

    @ApiModelProperty("出口车道关闭数量")
    @RedisCacheField(value = "OUT_LANE_CLOSE_NUMBER", type = RedisCacheFieldTypeEnum.FIELD)
    private String OUT_LANE_CLOSE_NUMBER;

    @ApiModelProperty("入口车道开启数量")
    @RedisCacheField(value = "IN_LANE_OPEN_NUMBER", type = RedisCacheFieldTypeEnum.FIELD)
    private String IN_LANE_OPEN_NUMBER;

    @ApiModelProperty("出口车道开启数量")
    @RedisCacheField(value = "OUT_LANE_OPEN_NUMBER", type = RedisCacheFieldTypeEnum.FIELD)
    private String OUT_LANE_OPEN_NUMBER;

    @ApiModelProperty("左摄像头url")
    @RedisCacheField(value = "LEFT_VIDEO_URL", type = RedisCacheFieldTypeEnum.FIELD)
    private String LEFT_VIDEO_URL;

    @ApiModelProperty("收费站名称")
    @RedisCacheField(value = "TOLLGATE_NAME", type = RedisCacheFieldTypeEnum.FIELD)
    private String TOLLGATE_NAME;

    @ApiModelProperty("右摄像头url")
    @RedisCacheField(value = "RIGHT_VIDEO_URL", type = RedisCacheFieldTypeEnum.FIELD)
    private String RIGHT_VIDEO_URL;

    @ApiModelProperty("左摄像头类型")
    @RedisCacheField(value = "LEFT_VIDEO_TYPE", type = RedisCacheFieldTypeEnum.FIELD)
    private String LEFT_VIDEO_TYPE;

    @ApiModelProperty("入口车道关闭数量")
    @RedisCacheField(value = "IN_LANE_CLOSE_NUMBER", type = RedisCacheFieldTypeEnum.FIELD)
    private String IN_LANE_CLOSE_NUMBER;

    @ApiModelProperty("所属管理中心机构编码")
    @RedisCacheField(value = "ORGCODE", type = RedisCacheFieldTypeEnum.FIELD)
    private String ORGCODE;

    @ApiModelProperty("管理中心名称")
    @RedisCacheField(value = "ORGNAME", type = RedisCacheFieldTypeEnum.FIELD)
    private String ORGNAME;

    @ApiModelProperty("封闭持续时间")
    @RedisCacheField(value = "DURATION", type = RedisCacheFieldTypeEnum.FIELD)
    private String DURATION;
}
