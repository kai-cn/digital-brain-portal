package com.kingroad.brainui.pc.tollage.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("大屏幕左侧车流量数据")
public class BigScreenLeftFlowDataDto {

    @ApiModelProperty("当日总车流量")
    private String dayFlow;

    @ApiModelProperty("客货比")
    private String proportion;

    @ApiModelProperty("客车流量")
    private String carFlow;

    @ApiModelProperty("货车流量")
    private String truckFlow;

    @ApiModelProperty("收费站入口流量")
    private String tollInFlow;

    @ApiModelProperty("收费站出口流量")
    private String tollOutFlow;

    @ApiModelProperty("ETC车流量")
    private String etcFlow;

    @ApiModelProperty("MTC车流量")
    private String mtcFlow;

    @ApiModelProperty("入赣流量")
    private String inProvince;

    @ApiModelProperty("出赣流量")
    private String outProvince;
}
