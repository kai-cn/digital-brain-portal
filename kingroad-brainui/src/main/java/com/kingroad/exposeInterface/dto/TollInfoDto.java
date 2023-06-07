package com.kingroad.exposeInterface.dto;

import com.kingroad.brainui.pc.tollAge.dto.TollLaneDto;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
@ApiModel("收费站信息")
public class TollInfoDto {

    @ApiModelProperty("通行状况(1：通畅；2：缓行；3：拥堵;4:严重拥堵)")
    private String ydType;

    @ApiModelProperty("出口车流量")
    private Integer outFlow;

    @ApiModelProperty("入口车流量")
    private Integer inFlow;

    @ApiModelProperty("所有车道信息")
    private List<TollLaneDto> lanesList;

    @ApiModelProperty("前七天时间")
    private List<String> time;

    @ApiModelProperty("前七天客车流量")
    private List<String> carFlow;

    @ApiModelProperty("前七天货车流量")
    private List<String> truckFlow;
}
