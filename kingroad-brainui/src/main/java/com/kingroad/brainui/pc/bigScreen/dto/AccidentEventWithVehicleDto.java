package com.kingroad.brainui.pc.bigScreen.dto;

import com.kingroad.brainui.pc.trafficIncident.dto.DispatchDto;
import com.kingroad.brainui.pc.trafficIncident.dto.LaneDto;
import com.kingroad.brainui.pc.trafficIncident.dto.RoadlaneDto;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * @author yf
 * @date 2022/4/1
 **/
@Data
@ApiModel("事故数据")
public class AccidentEventWithVehicleDto {

    @ApiModelProperty("救援工单号")
    private String rescueNo;

    @ApiModelProperty("路线编码")
    private String roadCode;

    @ApiModelProperty("路线名称")
    private String roadName;

    @ApiModelProperty("救援类型（事故/故障）")
    private String typename;

    @ApiModelProperty("站点")
    private String station;

    @ApiModelProperty("桩号")
    private String miles;

    @ApiModelProperty("经度")
    private String longitude;

    @ApiModelProperty("维度")
    private String latitude;

    @ApiModelProperty("状态(0:未工作,1:工作中)")
    private String status;

    @ApiModelProperty("车辆")
    private List<DispatchDto> dispath;

}
