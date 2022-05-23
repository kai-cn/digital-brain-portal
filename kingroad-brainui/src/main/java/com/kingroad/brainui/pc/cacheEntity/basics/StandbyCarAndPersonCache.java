package com.kingroad.brainui.pc.cacheEntity.basics;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@ApiModel(description = "待命人车")
@RedisCacheData("CACHE_STANDBY_CAR_AND_PERSON")
@NoArgsConstructor
@AllArgsConstructor
public class StandbyCarAndPersonCache {

    @ApiModelProperty("待命人员")
    @RedisCacheField("standbyPerson")
    private String standbyPerson;

    @ApiModelProperty("待命车辆")
    @RedisCacheField("standbyCar")
    private String standbyCar;

    @ApiModelProperty("总人数")
    @RedisCacheField("totalPerson")
    private String totalPerson;

    @ApiModelProperty("总车辆")
    @RedisCacheField("totalCar")
    private String totalCar;

    @ApiModelProperty("日期时间")
    @RedisCacheField("time")
    private String time;
}
