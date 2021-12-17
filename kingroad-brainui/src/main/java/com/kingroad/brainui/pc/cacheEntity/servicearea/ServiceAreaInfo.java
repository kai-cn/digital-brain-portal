package com.kingroad.brainui.pc.cacheEntity.servicearea;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;

/**
 * @author yf
 * @date 2021/12/15
 */
@Data
@Slf4j
@ApiModel(description = "服务区基础信息")
@RedisCacheData(value = "SERVICE_AREA_CACHE")
public class ServiceAreaInfo {

    @ApiModelProperty("主键")
    @RedisCacheField(value = "id")
    private String id;

    @ApiModelProperty("所属路线编码")
    @RedisCacheField(value = "roadCode")
    private String roadCode;

    @ApiModelProperty("服务区业务唯一编码")
    @RedisCacheField(value = "idCard")
    private String idCard;

    @ApiModelProperty("服务区编码")
    @RedisCacheField(value = "serviceCode")
    private String serviceCode;

    @ApiModelProperty("服务区名称")
    @RedisCacheField(value = "serviceName")
    private String serviceName;

    @ApiModelProperty("桩号")
    @RedisCacheField(value = "pileNo")
    private String pileNo;

    @ApiModelProperty("方向")
    @RedisCacheField(value = "direction")
    private String direction;

    @ApiModelProperty("所属机构名称")
    @RedisCacheField(value = "orgName")
    private String orgName;

    @ApiModelProperty("管理中心机构编码")
    @RedisCacheField(value = "orgCode")
    private String orgCode;

    @ApiModelProperty("车位数")
    @RedisCacheField(value = "parkingNum")
    private String parkingNum;

    @ApiModelProperty("经度")
    @RedisCacheField(value = "longitude")
    private String longitude;

    @ApiModelProperty("纬度")
    @RedisCacheField(value = "latitude")
    private String latitude;

    @ApiModelProperty("营业日期")
    @RedisCacheField(value = "businessDate")
    private String businessDate;

    @ApiModelProperty("所属路段编码")
    @RedisCacheField(value = "sectionCode")
    private String sectionCode;

    @ApiModelProperty("所属路段名称")
    @RedisCacheField(value = "sectionName")
    private String sectionName;

    @ApiModelProperty("城市编码")
    @RedisCacheField(value = "cityCode")
    private String cityCode;

    @ApiModelProperty("行政区名称")
    @RedisCacheField(value = "districtName")
    private String districtName;

    @ApiModelProperty("入口监控点编号(通用唯一识别码UUID)，多个以英文逗号分割")
    @RedisCacheField(value = "inMonitorResource")
    private String inMonitorResource;

    @ApiModelProperty("出口监控点编号(通用唯一识别码UUID)，多个以英文逗号分割")
    @RedisCacheField(value = "outMonitorResource")
    private String outMonitorResource;

    @ApiModelProperty("外广场监控点编号(通用唯一识别码UUID)，多个以英文逗号分割")
    @RedisCacheField(value = "outSquareMonitorResource")
    private String outSquareMonitorResource;

    @ApiModelProperty("内场监控点编号(通用唯一识别码UUID)，多个以英文逗号分割")
    @RedisCacheField(value = "inSquareMonitorResource")
    private String inSquareMonitorResource;

    @ApiModelProperty("实时天气数据Json")
    @RedisCacheField(value = "rtWeatherFull")
    private String rtWeatherFull;


}
