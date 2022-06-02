package com.kingroad.brainui.pc.cacheEntity.basics.inside;

import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author Lew
 * @desc 时段信息-实体类
 * @since 2022-05-19
 */
@Data
@ApiModel(description = "时段信息")
public class TimeCountDto {

    @ApiModelProperty("时间段")
    @RedisCacheField("time")
    private String time;

    @ApiModelProperty("数量")
    @RedisCacheField("theNum")
    private String theNum;

}
