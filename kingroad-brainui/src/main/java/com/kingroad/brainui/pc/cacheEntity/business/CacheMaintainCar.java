package com.kingroad.brainui.pc.cacheEntity.business;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;


@Data
@ApiModel(description = "养护巡查车辆")
@RedisCacheData("CACHE_MAINTAIN_CAR")
public class CacheMaintainCar {

    @ApiModelProperty("机构名称")
    @RedisCacheField("orgName")
    private String orgName;

    @ApiModelProperty("机构编码")
    @RedisCacheField("orgCode")
    private String orgCode;

    @ApiModelProperty("路段名称")
    @RedisCacheField("sectionName")
    private String sectionName;

    @ApiModelProperty("路段编号")
    @RedisCacheField("sectionCode")
    private String sectionCode;

    @ApiModelProperty("经度")
    @RedisCacheField("longitude")
    private String longitude;

    @ApiModelProperty("纬度")
    @RedisCacheField("latitude")
    private String latitude;

    @ApiModelProperty("角度")
    @RedisCacheField("angle")
    private String angle;

    @ApiModelProperty("状态(0:未工作,1:工作中)")
    @RedisCacheField("status")
    private String status;

    @ApiModelProperty("巡查车辆")
    @RedisCacheField("patrolCar")
    private String patrolCar;

    @ApiModelProperty("巡查人员")
    @RedisCacheField("usersNames")
    private String usersNames;

    @ApiModelProperty("巡查开始时间")
    @RedisCacheField("startTime")
    private String startTime;

    @ApiModelProperty("巡查路段")
    @RedisCacheField("tenderName")
    private String tenderName;
}
