package com.kingroad.brainui.pc.tollage.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
@ApiModel(description = "收费站屏幕数据")
public class TollScreenDataDto {

    @ApiModelProperty("收费站信息集合")
    private List<TollScreenInfoDto> tollList;

    @ApiModelProperty("封闭数量")
    private String closeNumber;

    @ApiModelProperty("拥堵数量")
    private String ydNumber;

    @ApiModelProperty("管控率")
    private String controlRate;

    @ApiModelProperty("收费站总数")
    private long totalToll;

    @ApiModelProperty("车道管控总数")
    private double laneTotalCount;

    @ApiModelProperty("管制收费站总数")
    private int restrictionCount;
}
