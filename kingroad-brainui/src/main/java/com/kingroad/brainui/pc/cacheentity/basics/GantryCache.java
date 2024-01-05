package com.kingroad.brainui.pc.cacheentity.basics;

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
@ApiModel(description = "门架信息")
@RedisCacheData("GANTRY_CACHE")
public class GantryCache {

    @ApiModelProperty("主键")
    @RedisCacheField("id")
    private String id;

    @ApiModelProperty("门架编号")
    @RedisCacheField("gantryCode")
    private String gantryCode;

    @ApiModelProperty("门架名称")
    @RedisCacheField("gantryName")
    private String gantryName;

    @ApiModelProperty("所属路线编码")
    @RedisCacheField("roadCode")
    private String roadCode;

    @ApiModelProperty("所属路段编码")
    @RedisCacheField("sectionCode")
    private String sectionCode;

    @ApiModelProperty("所属收费站")
    @RedisCacheField("tollCode")
    private String tollCode;

    @ApiModelProperty("管理中心机构编码")
    @RedisCacheField("orgCode")
    private String orgCode;

    @ApiModelProperty("门架Hex编码")
    @RedisCacheField("hexCode")
    private String hexCode;

    @ApiModelProperty("所属用户组")
    @RedisCacheField("belongGroup")
    private String belongGroup;

    @ApiModelProperty("0：上行，1：下行")
    @RedisCacheField("direction")
    private String direction;

    @ApiModelProperty("桩号")
    @RedisCacheField("pileNo")
    private String pileNo;

    @ApiModelProperty("经度")
    @RedisCacheField("lon")
    private String lon;

    @ApiModelProperty("纬度")
    @RedisCacheField("lat")
    private String lat;

    @ApiModelProperty("描述")
    @RedisCacheField("remark")
    private String remark;

    @ApiModelProperty("是否虚门架（0：否，1：是）")
    @RedisCacheField("isVirtual")
    private String isVirtual;

    @ApiModelProperty("里程")
    @RedisCacheField("mileage")
    private String mileage;

    @ApiModelProperty("门架类型（0：收费门架，1：交调门架）")
    @RedisCacheField("gantryType")
    private String gantryType;

    @ApiModelProperty("边界门架类型（0：入口，1：出口）")
    @RedisCacheField("boundaryGantryType")
    private String boundaryGantryType;

    @ApiModelProperty("城市编码")
    @RedisCacheField("cityCode")
    private String cityCode;

    @ApiModelProperty("行政区名称")
    @RedisCacheField("districtName")
    private String districtName;

    @ApiModelProperty("实时天气数据Json")
    @RedisCacheField("rtWeatherFull")
    private String rtWeatherFull;
}
