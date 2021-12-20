package com.kingroad.brainui.pc.cacheEntity.business.inside;

import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(description = "建管工程内部类")
public class ConstructManageDto {

    @ApiModelProperty("总数")
    @RedisCacheField("total")
    private String total;

    @ApiModelProperty("改扩建")
    @RedisCacheField("expansion")
    private String expansion;

    @ApiModelProperty("新建")
    @RedisCacheField("new")
    private String newly;
}
