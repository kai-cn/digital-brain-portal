package com.kingroad.brainui.pc.trafficIncident.dto;

import com.kingroad.brainui.pc.rescue.dto.RescueStaticsDto;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * @author yangfu
 * @date 2022/4/8 15:44
 **/
@Data
@ApiModel("交通事故统计数据")
public class AccidentEventStaticsDto {

    @ApiModelProperty("救援驻点统计")
    private RescueStaticsDto rescueStaticsDto;

    @ApiModelProperty("事故交通事件数据")
    private List<TrafficIncidentListDto> trafficIncidentListDtoList;

}
