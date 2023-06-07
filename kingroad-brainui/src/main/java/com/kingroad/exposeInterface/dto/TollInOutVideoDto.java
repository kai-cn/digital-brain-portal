package com.kingroad.exposeInterface.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class TollInOutVideoDto {

    @ApiModelProperty("左视频url")
    private String leftVideoUrl;

    @ApiModelProperty("右视频url")
    private String rightVideoUrl;
}
