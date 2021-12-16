package com.kingroad.brainui.pc.cacheEntity.basics;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * @Author: jiaokunpeng
 * @Date: 2021/12/15 09:15
 */
@Data
@ApiModel(description = "道路监控点资源信息")
@RedisCacheData("MONITOR_RESOURCE_LANE")
public class MONITOR_RESOURCE_LANE {

    @ApiModelProperty("监控点编号")
    @RedisCacheField("cameraIndexCode")
    private String cameraIndexCode;

    @ApiModelProperty("监控点名称")
    @RedisCacheField("name")
    private String name;

    @ApiModelProperty("监控资源状态[0:离线,1:在线]")
    @RedisCacheField("status")
    private String status;

    @ApiModelProperty("监控资源类型[0:枪机,1:半球,2:快球,3:带云机]")
    @RedisCacheField("camera_type")
    private String camera_type;

    @ApiModelProperty("经度")
    @RedisCacheField("longitude")
    private String longitude;

    @ApiModelProperty("纬度")
    @RedisCacheField("latitude")
    private String latitude;
}
