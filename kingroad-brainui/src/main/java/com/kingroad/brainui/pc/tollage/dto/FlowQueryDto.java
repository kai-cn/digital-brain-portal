package com.kingroad.brainui.pc.tollage.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "省界/收费站车流 请求参数")
public class FlowQueryDto {

    @ApiModelProperty("车流类型 [0:总流量 1:客车 2:货车]")
    private String flowType;

    @ApiModelProperty("省界/收费站标识 [0:收费站,1:省界,2:总流量,3:门架,4:管理中心-收费站,5:管理中心-门架]")
    private String isGantry;

    @ApiModelProperty("出入口标识 [0入口/上行,1出口/下行,2,出入口/上下行]")
    private String inout;

    @ApiModelProperty("排序方式  [desc:降序,asc:升序,all:总流量排序方式]")
    private String orderBy;

    @ApiModelProperty("开始日期 [格式:yyyy-MM-dd]")
    private String startTime;

    @ApiModelProperty("结束日期 [格式:yyyy-MM-dd]")
    private String endTime;

    @ApiModelProperty("折线图接口是否差额排序参数: [0:否, 1:是]")
    private String isOrderByCe;

    @ApiModelProperty("钻取详情接口参数: 省界/收费站/门架名称")
    private String crossName;

    @ApiModelProperty("管理中心差额差幅查询字典类型参数")
    private String dictTypeCode;

    @ApiModelProperty("管理中心差额差幅查询过滤参数,多个以逗号分隔")
    private String[] values;

    @ApiModelProperty("车流类型 [0：汇总数据 1：按日数据]")
    private String exType;
}
