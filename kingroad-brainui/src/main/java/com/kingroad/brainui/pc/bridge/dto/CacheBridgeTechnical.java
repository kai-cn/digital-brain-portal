package com.kingroad.brainui.pc.bridge.dto;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@RedisCacheData("CACHE_BRIDGE_TECHNIACL")
public class CacheBridgeTechnical {

    @ApiModelProperty("稳定数")
    @RedisCacheField(value = "stable")
    private Integer stable;

    @ApiModelProperty("上升数")
    @RedisCacheField(value = "rise")
    private Integer rise;

    @ApiModelProperty("下降数")
    @RedisCacheField(value = "decline")
    private Integer decline;

    /*@ApiModelProperty("所属路段编码")
    @RedisCacheField(value = "sectionCode")
    private String sectionCode;

    @ApiModelProperty("所属路段名称")
    @RedisCacheField(value = "sectionName")
    private String sectionName;*/
}
