package com.kingroad.brainui.pc.cacheEntity.basics.inside;

import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(description = "救援车辆内部类")
public class CarStatistics {

    @ApiModelProperty("车辆数量")
    @RedisCacheField("carNum")
    private String carNum;

    @ApiModelProperty("车辆总数")
    @RedisCacheField("totalCar")
    private String totalCar;

    @ApiModelProperty("占比")
    @RedisCacheField("proportion")
    private String proportion;

    @ApiModelProperty("车辆类型")
    @RedisCacheField("carType")
    private String carType;

    @ApiModelProperty("车辆类型名称")
    @RedisCacheField("carTypeName")
    private String carTypeName;
}
