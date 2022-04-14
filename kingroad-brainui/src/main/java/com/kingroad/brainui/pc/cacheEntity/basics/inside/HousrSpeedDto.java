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
@ApiModel(description = "近两小时车速")
public class HousrSpeedDto {

    @ApiModelProperty("时间")
    @RedisCacheField("time")
    private String time;

    @ApiModelProperty("车速")
    @RedisCacheField("speed")
    private String speed;
}
