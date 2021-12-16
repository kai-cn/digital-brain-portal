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
@ApiModel(description = "服务区信息")
@RedisCacheData("SERVICE_AREA_CACHE")
public class ServiceAreaCache {

    @ApiModelProperty("主键")
    @RedisCacheField("id")
    private String id;

    @ApiModelProperty("所属路线编码")
    @RedisCacheField("roadCode")
    private String roadCode;

    @ApiModelProperty("服务区业务唯一编码")
    @RedisCacheField("idCard")
    private String idCard;

    @ApiModelProperty("服务区编码")
    @RedisCacheField("serviceCode")
    private String serviceCode;

    @ApiModelProperty("服务区名称")
    @RedisCacheField("serviceName")
    private String serviceName;

    @ApiModelProperty("桩号")
    @RedisCacheField("pileNo")
    private String pileNo;

    @ApiModelProperty("方向")
    @RedisCacheField("direction")
    private String direction;

    @ApiModelProperty("所属机构名称")
    @RedisCacheField("orgName")
    private String orgName;

    @ApiModelProperty("管理中心机构编码")
    @RedisCacheField("orgCode")
    private String orgCode;

    @ApiModelProperty("车位数")
    @RedisCacheField("parkingNum")
    private String parkingNum;

    @ApiModelProperty("经度")
    @RedisCacheField("longitude")
    private String longitude;

    @ApiModelProperty("纬度")
    @RedisCacheField("latitude")
    private String latitude;

    @ApiModelProperty("营业日期")
    @RedisCacheField("businessDate")
    private String businessDate;

    @ApiModelProperty("所属路段编码")
    @RedisCacheField("sectionCode")
    private String sectionCode;

    @ApiModelProperty("所属路段名称")
    @RedisCacheField("sectionName")
    private String sectionName;

    @ApiModelProperty("城市编码")
    @RedisCacheField("cityCode")
    private String cityCode;

    @ApiModelProperty("行政区名称")
    @RedisCacheField("districtName")
    private String districtName;

    @ApiModelProperty("入口监控点编号(通用唯一识别码UUID)，多个以英文逗号分割")
    @RedisCacheField("inMonitorResource")
    private String inMonitorResource;

    @ApiModelProperty("出口监控点编号(通用唯一识别码UUID)，多个以英文逗号分割")
    @RedisCacheField("outMonitorResource")
    private String outMonitorResource;

    @ApiModelProperty("外广场监控点编号(通用唯一识别码UUID)，多个以英文逗号分割")
    @RedisCacheField("outSquareMonitorResource")
    private String outSquareMonitorResource;

    @ApiModelProperty("内场监控点编号(通用唯一识别码UUID)，多个以英文逗号分割")
    @RedisCacheField("inSquareMonitorResource")
    private String inSquareMonitorResource;

    @ApiModelProperty("实时天气数据Json")
    @RedisCacheField("rtWeatherFull")
    private String rtWeatherFull;
}
