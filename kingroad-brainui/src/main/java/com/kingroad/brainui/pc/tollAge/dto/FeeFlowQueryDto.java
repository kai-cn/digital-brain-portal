package com.kingroad.brainui.pc.tollAge.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "收费车流量分析请求参数")
public class FeeFlowQueryDto {

    @ApiModelProperty("开始日期 [格式:xxxx-xx-xx]")
    private String startTime;

    @ApiModelProperty("结束日期 [格式:xxxx-xx-xx]")
    private String endTime;
}
