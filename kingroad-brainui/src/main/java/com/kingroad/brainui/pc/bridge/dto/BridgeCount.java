package com.kingroad.brainui.pc.bridge.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("桥梁基础信息统计")
public class BridgeCount {

    @ApiModelProperty("桥梁总数")
    private Integer total;

    @ApiModelProperty("特大桥数")
    private Integer supNum;

    @ApiModelProperty("大桥数")
    private Integer longNum;

    @ApiModelProperty("中小桥数")
    private Integer middleSmallNum;
}
