package com.kingroad.brainui.pc.cacheEntity.basics.inside;

import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author Lew
 * @desc 车辆类型信息-实体类
 * @since 2022-05-19
 */
@Data
@ApiModel(description = "车辆类型信息")
public class CarTypeDto {

    @ApiModelProperty("指标类型编码")
    @RedisCacheField("statisticsType")
    private String statisticsType;

    @ApiModelProperty("指标类型名称")
    @RedisCacheField("statisticsTypeName")
    private String statisticsTypeName;

    @ApiModelProperty("统计数量")
    @RedisCacheField("countNum")
    private String countNum;

    @ApiModelProperty("占比")
    @RedisCacheField("percentage")
    private String percentage;

}
