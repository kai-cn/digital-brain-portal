package com.kingroad.brainui.pc.maintain.dto;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author yangfu
 * @date 2022/4/12 14:56
 **/
@Data
@ApiModel(description = "机电设备在线率")
public class EquipmentOnlineDto {

    @ApiModelProperty("门架在线率")
    private String gantryOnlinRate;

    @ApiModelProperty("车道设备在线率")
    private String laneOnlinRate;

    @ApiModelProperty("情报板在线率")
    private String boardOnlinRate;

    @ApiModelProperty("监控视频在线率")
    private String vedioOnlinRate;

    @ApiModelProperty("收费门架在线率")
    private String chargeGantryOnlineRate;
}
