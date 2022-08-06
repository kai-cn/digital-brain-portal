package com.kingroad.brainui.pc.tollAge.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "省界/收费站车流 请求参数")
public class FlowQueryDto {

    @ApiModelProperty("省界/收费站标识 [0:收费站,1:省界,2:总流量,3:门架]")
    private String isGantry;

    @ApiModelProperty("出入口标识 [0入口/上行,1出口/下行,2,出入口/上下行]")
    private String inout;

    @ApiModelProperty("排序方式  [desc:降序,asc:升序,all:总流量排序方式]")
    private String orderBy;

    @ApiModelProperty("开始日期 [格式:xxxx-xx-xx]")
    private String startTime;

    @ApiModelProperty("结束日期 [格式:xxxx-xx-xx]")
    private String endTime;
}
