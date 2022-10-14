package com.kingroad.brainui.pc.bridge.dto;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * BridgeTrafficFlow Description
 * 车流信息、超重信息
 *
 * @author 59986
 * @date 2022-08-29 10:33
 */
@Data
@ApiModel(description = "称重数据列表")
@RedisCacheData("CACHE_WEIGH_LIST")
public class CacheWeighDataList {

    @ApiModelProperty("数据类型")
    @RedisCacheField(value = "dataType", type = RedisCacheFieldTypeEnum.FIELD)
    private String dataType;

    @ApiModelProperty("车牌")
    @RedisCacheField(value = "plateNo", type = RedisCacheFieldTypeEnum.FIELD)
    private String plateNo;

    @ApiModelProperty("采集点")
    @RedisCacheField(value = "location", type = RedisCacheFieldTypeEnum.FIELD)
    private String location;

    @ApiModelProperty("车牌颜色")
    @RedisCacheField(value = "plateColor", type = RedisCacheFieldTypeEnum.FIELD)
    private String plateColor;

    @ApiModelProperty("车牌类型")
    @RedisCacheField(value = "plateType", type = RedisCacheFieldTypeEnum.FIELD)
    private String plateType;

    @ApiModelProperty("车颜色")
    @RedisCacheField(value = "vehicleColor", type = RedisCacheFieldTypeEnum.FIELD)
    private String vehicleColor;

    @ApiModelProperty("车类型")
    @RedisCacheField(value = "vehicleType", type = RedisCacheFieldTypeEnum.FIELD)
    private String vehicleType;

    @ApiModelProperty("车速")
    @RedisCacheField(value = "vehicleSpeed", type = RedisCacheFieldTypeEnum.FIELD)
    private String vehicleSpeed;

    @ApiModelProperty("是否超重")
    @RedisCacheField(value = "isOverWeight", type = RedisCacheFieldTypeEnum.FIELD)
    private String isOverWeight;

    @ApiModelProperty("轴数")
    @RedisCacheField(value = "axleNum", type = RedisCacheFieldTypeEnum.FIELD)
    private String axleNum;

    @ApiModelProperty("超重")
    @RedisCacheField(value = "overWeight", type = RedisCacheFieldTypeEnum.FIELD)
    private String overWeight;

    @ApiModelProperty("重量")
    @RedisCacheField(value = "vehicleWeight", type = RedisCacheFieldTypeEnum.FIELD)
    private String vehicleWeight;

    @ApiModelProperty("限重")
    @RedisCacheField(value = "limitWeight", type = RedisCacheFieldTypeEnum.FIELD)
    private String limitWeight;

    @ApiModelProperty("称重时间")
    @RedisCacheField(value = "checkTime", type = RedisCacheFieldTypeEnum.FIELD)
    private String checkTime;

    @ApiModelProperty("超载率")
    @RedisCacheField(value = "loadRate", type = RedisCacheFieldTypeEnum.FIELD)
    private String loadRate;

}
