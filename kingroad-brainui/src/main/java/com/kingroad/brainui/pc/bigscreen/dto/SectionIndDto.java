package com.kingroad.brainui.pc.bigscreen.dto;

import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
@ApiModel("路段里程")
public class SectionIndDto {

    @ApiModelProperty("路段名称")
    @RedisCacheField("sectionName")
    private String roadName;

    @ApiModelProperty("开始桩号")
    @RedisCacheField("startPileNo")
    private String startPileNo;

    @ApiModelProperty("结束桩号")
    @RedisCacheField("endPileNo")
    private String endPileNo;

    @ApiModelProperty("事故级别1-中黄色，2-高红色")
    @RedisCacheField("level")
    private String level;

    @ApiModelProperty("事故数量")
    @RedisCacheField("accidents")
    private String accidents;

    @ApiModelProperty("经纬度")
    @RedisCacheField(value = "lnglats", type = RedisCacheFieldTypeEnum.LIST)
    private List<LongLatiDto> points;
}
