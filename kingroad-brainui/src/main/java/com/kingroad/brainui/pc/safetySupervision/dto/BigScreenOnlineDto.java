package com.kingroad.brainui.pc.safetySupervision.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(description = "大屏机电养护实体类")
public class BigScreenOnlineDto {

    @ApiModelProperty("门架抓拍在线率")
    private String gantryOnlinRate;

    @ApiModelProperty("车道设备在线率")
    private String laneOnlinRate;

    @ApiModelProperty("情报板在线率")
    private String boardOnlinRate;

    @ApiModelProperty("监控视频在线率")
    private String vedioOnlinRate;
}
