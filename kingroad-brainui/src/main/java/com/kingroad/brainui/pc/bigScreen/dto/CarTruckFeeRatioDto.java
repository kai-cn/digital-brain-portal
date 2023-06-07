package com.kingroad.brainui.pc.bigScreen.dto;

import com.alibaba.fastjson.JSONObject;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("收费客货占比")
public class CarTruckFeeRatioDto {

    @ApiModelProperty("客车(万辆)")
    private String carFlow;

    @ApiModelProperty("客车占比(%)")
    private String carRatio;

    @ApiModelProperty("货车(万辆)")
    private String truckFlow;

    @ApiModelProperty("货车占比(%)")
    private String truckRatio;

    @ApiModelProperty("占比饼图")
    private JSONObject pieJson;
}
