package com.kingroad.brainui.pc.cacheEntity.basics;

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
@ApiModel(description = "非道路监控资源信息")
@RedisCacheData("MONITOR_RESOURCE")
public class MonitorResource {

    @ApiModelProperty("监控资源编号")
    @RedisCacheField("monitorResourceNo")
    private String monitorResourceNo;

    @ApiModelProperty("监控资源名称")
    @RedisCacheField("monitorResourceName")
    private String monitorResourceName;

    @ApiModelProperty("监控资源状态[0:离线,1:在线]")
    @RedisCacheField("status")
    private String status;

    @ApiModelProperty("监控资源类型[0:枪机,1:半球,2:快球,3:带云机]")
    @RedisCacheField("monitorResourceType")
    private String monitorResourceType;
}
