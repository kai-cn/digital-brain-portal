package com.kingroad.brainui.pc.cacheEntity.basics.inside;

import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author Lew
 * @desc 救援事件信息-实体类
 * @since 2022-05-19
 */
@Data
@ApiModel(description = "救援事件信息")
public class RescueEventsDto {

    @ApiModelProperty("救援类型")
    @RedisCacheField("rescueType")
    private String rescueType;

    @ApiModelProperty("救援事件类型名称")
    @RedisCacheField("rescueTypeName")
    private String rescueTypeName;

    @ApiModelProperty("统计数量")
    @RedisCacheField("countNum")
    private String countNum;

}
