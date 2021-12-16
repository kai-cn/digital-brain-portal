package com.kingroad.brainui.pc.cacheEntity.toll;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "收费站车道关闭统计")
@RedisCacheData("CACHE_TOLL_LANE")
public class CacheTollLane {

    @ApiModelProperty("所属收费站国编")
    @RedisCacheField("tollCode")
    private String tollCode;

    @ApiModelProperty("车道名称")
    @RedisCacheField("name")
    private String name;


    @ApiModelProperty("车道编码")
    @RedisCacheField("code")
    private String code;


    @ApiModelProperty("经度")
    @RedisCacheField("lon")
    private String lon;

    @ApiModelProperty("纬度")
    @RedisCacheField("lat")
    private String lat;

    @ApiModelProperty("所属管理中心机构编码")
    @RedisCacheField("orgCode")
    private String orgCode;


    @ApiModelProperty("所属机构名称")
    @RedisCacheField("orgName")
    private String orgName;



}
