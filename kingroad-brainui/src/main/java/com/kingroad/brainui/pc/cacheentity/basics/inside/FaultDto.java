package com.kingroad.brainui.pc.cacheentity.basics.inside;

import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @author zzj
 * @ClassName FaultDto
 * @Description
 * @Date 2023/8/15 16:03
 * @Version 1.0.0
 **/
@ApiModel("故障信息缓存实体")
@Getter
@Setter
public class FaultDto {

    @ApiModelProperty("id")
    @RedisCacheField("id")
    private String id;

    @ApiModelProperty("故障位置")
    @RedisCacheField("location")
    private String location;

    @ApiModelProperty("故障上报时间")
    @RedisCacheField("reportTime")
    private Date reportTime;

    @ApiModelProperty("故障状态")
    @RedisCacheField("status")
    private String status;

    @ApiModelProperty("故障等级")
    @RedisCacheField("level")
    private String level;

    @ApiModelProperty("故障描述")
    @RedisCacheField("description")
    private String description;

    @ApiModelProperty("故障设备名称")
    @RedisCacheField("deviceName")
    private String deviceName;

    @ApiModelProperty("经度")
    @RedisCacheField("longitude")
    private BigDecimal longitude;

    @ApiModelProperty("纬度")
    @RedisCacheField("latitude")
    private BigDecimal latitude;

}
