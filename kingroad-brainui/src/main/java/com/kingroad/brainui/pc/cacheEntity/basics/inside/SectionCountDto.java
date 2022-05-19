package com.kingroad.brainui.pc.cacheEntity.basics.inside;

import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author Lew
 * @desc 路段统计信息-实体类
 * @since 2022-05-19
 */
@Data
@ApiModel(description = "路段统计信息")
public class SectionCountDto {

    @ApiModelProperty("路段名称")
    @RedisCacheField("sectionName")
    private String sectionName;

    @ApiModelProperty("统计数量")
    @RedisCacheField("countNum")
    private String countNum;

    @ApiModelProperty("排名")
    @RedisCacheField("rank")
    private String rank;

}
