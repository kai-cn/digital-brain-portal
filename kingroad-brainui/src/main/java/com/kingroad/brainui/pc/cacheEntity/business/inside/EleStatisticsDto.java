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
@ApiModel(description = "机电统计内部类")
public class EleStatisticsDto {

    @ApiModelProperty("接入设备总在线率")
    @RedisCacheField("onlineEquipment")
    private String onlineEquipment;

    @ApiModelProperty("故障数")
    @RedisCacheField("breakdownCount")
    private String breakdownCount;

    @ApiModelProperty("维修数")
    @RedisCacheField("maintainCount")
    private String maintainCount;
}
