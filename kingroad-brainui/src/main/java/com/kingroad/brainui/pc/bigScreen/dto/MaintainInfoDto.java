package com.kingroad.brainui.pc.bigScreen.dto;

import com.kingroad.brainui.pc.cacheEntity.business.inside.MainStatisticsDto;
import com.kingroad.brainui.pc.maintain.dto.MaintainRepairDetailDto;
import com.kingroad.brainui.pc.maintain.dto.PatrolCarDto;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * @author yangfu
 * @date 2022/4/12 14:13
 **/
@Data
@ApiModel("养护信息")
public class MaintainInfoDto {

    @ApiModelProperty("巡查车辆")
    private List<PatrolCarDto> patrolCarList;

    @ApiModelProperty("养护维修作业点")
    private List<MaintainRepairDetailDto> maintainRepairDetailList;

    @ApiModelProperty("统计字段")
    private MainStatisticsDto statistics;
}
