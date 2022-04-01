package com.kingroad.brainui.pc.trafficIncident.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author yf
 * @date 2022/4/1
 **/
@Data
public class BlockDto {

    @ApiModelProperty("阻塞车道编号")
    private String cdcode;
}
