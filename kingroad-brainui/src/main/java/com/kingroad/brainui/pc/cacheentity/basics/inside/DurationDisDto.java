package com.kingroad.brainui.pc.cacheentity.basics.inside;

import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author Lew
 * @desc 救援处理信息-实体类
 * @since 2022-05-19
 */
@Data
@ApiModel(description = "救援处理信息")
public class DurationDisDto {

    @ApiModelProperty("故障处理数量")
    @RedisCacheField("theNum")
    private String fixNum;

    @ApiModelProperty("百分比")
    @RedisCacheField("percentage")
    private String percentage;

    @ApiModelProperty("指标类型")
    @RedisCacheField("statisticsTypeCode")
    private String statisticType;

    @ApiModelProperty("指标名称")
    @RedisCacheField("statisticsTypeName")
    private String statisticName;

}
