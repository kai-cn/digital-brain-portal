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
@ApiModel(description = "设备信息详情")
public class EquipmentDetailDto {

    @ApiModelProperty("设备名称")
    @RedisCacheField("equipmentName")
    private String equipmentName;

    @ApiModelProperty("设备离线数")
    @RedisCacheField("offlineNums")
    private String offlineNums;

    @ApiModelProperty("总数量")
    @RedisCacheField("totalNums")
    private String totalNums;
}
