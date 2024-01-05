package com.kingroad.brainui.pc.cacheentity.business.inside;

import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(description = "机电详情内部类")
public class EleTroublePointDto {

    @ApiModelProperty("故障级别  [0:轻微,1:一般,2:严重] ")
    @RedisCacheField("level")
    private String level;

    @ApiModelProperty("路段名称")
    @RedisCacheField("sectionName")
    private String sectionName;

    @ApiModelProperty("路段编码")
    @RedisCacheField("sectionCode")
    private String sectionCode;

    @ApiModelProperty("经度")
    @RedisCacheField("longitude")
    private String longitude;

    @ApiModelProperty("纬度")
    @RedisCacheField("latitude")
    private String latitude;

    @ApiModelProperty("状态 [0:未工作 1:工作中]")
    @RedisCacheField("status")
    private String status;
}
