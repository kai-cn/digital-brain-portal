package com.kingroad.brainui.pc.bigScreen.dto;

import io.swagger.annotations.ApiModelProperty;
import io.swagger.annotations.ApiParam;
import lombok.Getter;
import lombok.Setter;

/**
 * CountDto Description
 *
 * @author Alec
 * @date 2023-09-21 17:05
 */
@Getter
@Setter
public class CountDto {

    @ApiModelProperty("类型-1收费站、2养护站、3救援驻点、4维护组、5监控视频、6视频电话、7救援车辆")
    private String type;

    @ApiModelProperty("数量")
    private Integer nums;

}
