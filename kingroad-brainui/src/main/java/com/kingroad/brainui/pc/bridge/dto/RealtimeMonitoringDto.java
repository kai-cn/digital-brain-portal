package com.kingroad.brainui.pc.bridge.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("超重车辆实时监测数据")
public class RealtimeMonitoringDto {

    @ApiModelProperty("桥梁列表主键")
    private String keyCode;

    @ApiModelProperty("桥梁编码")
    private String bridgeCode;

    @ApiModelProperty("桥梁名称")
    private String bridgeName;

    @ApiModelProperty("超载量")
    private String overLoad;//overWeight

    @ApiModelProperty("时间")
    private String time;//checkTime

    @ApiModelProperty("纬度")
    private String latitude;

    @ApiModelProperty("经度")
    private String longitude;

    @ApiModelProperty("跨径类型  1：特大桥，2：大桥，3：中桥，4：小桥")
    private String spanType;

    @ApiModelProperty("车牌号")
    private String plateNo;

    @ApiModelProperty("所属管理中心")
    private String orgName;
}
