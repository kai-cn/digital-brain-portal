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
@ApiModel(description = "养护施工内部类")
public class MaintenanceTypeDetail {

    @ApiModelProperty("分类名称")
    @RedisCacheField("typeName")
    private String typeName;

    @ApiModelProperty("数量")
    @RedisCacheField("nums")
    private String nums;

    @ApiModelProperty("排名")
    @RedisCacheField("rank")
    private String rank;
}
