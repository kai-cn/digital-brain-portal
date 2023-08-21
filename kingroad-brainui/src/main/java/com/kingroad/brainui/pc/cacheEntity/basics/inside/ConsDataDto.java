package com.kingroad.brainui.pc.cacheEntity.basics.inside;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

/**
 * @author zzj
 * @ClassName ConsDataDto
 * @Description 施工作业数据
 * @Date 2023/8/15 15:50
 * @Version 1.0.0
 **/
@ApiModel("施工作业数据缓存实体")
@RedisCacheData("CACHE_CONS_LOCATION")
@Getter
@Setter
public class ConsDataDto {

    @ApiModelProperty("id")
    @RedisCacheField("id")
    private String id;

    @ApiModelProperty("作业名称")
    @RedisCacheField("name")
    private String name;

    @ApiModelProperty("路段名称")
    @RedisCacheField("sectionName")
    private String sectionName;

    @ApiModelProperty("作业类型")
    @RedisCacheField("type")
    private String type;

    @ApiModelProperty("所属组织")
    @RedisCacheField("maintainName")
    private String maintainName;

    @ApiModelProperty("路线编码")
    @RedisCacheField("roadCode")
    private String roadCode;

    @ApiModelProperty("起点桩号")
    @RedisCacheField("startPileNo")
    private String startPileNo;

    @ApiModelProperty("终点桩号")
    @RedisCacheField("endPileNo")
    private String endPileNo;

    @ApiModelProperty("计划开始时间")
    @RedisCacheField("planStartTime")
    private Date planStartTime;

    @ApiModelProperty("实际开始时间")
    @RedisCacheField("startTime")
    private Date startTime;

    @ApiModelProperty("计划结束时间")
    @RedisCacheField("planEndTime")
    private Date planEndTime;

    @ApiModelProperty("实际结束时间")
    @RedisCacheField("endTime")
    private Date endTime;

    @ApiModelProperty("经度")
    @RedisCacheField("longitude")
    private String longitude;

    @ApiModelProperty("纬度")
    @RedisCacheField("latitude")
    private String latitude;

}
