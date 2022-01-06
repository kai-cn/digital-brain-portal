package com.kingroad.brainui.pc.maintain.dto;

import com.kingroad.brainui.pc.cacheEntity.business.inside.MainClassDto;
import com.kingroad.brainui.pc.cacheEntity.business.inside.MainOrgCoverages;
import com.kingroad.brainui.pc.cacheEntity.business.inside.MainRoadDto;
import com.kingroad.brainui.pc.cacheEntity.business.inside.MainStatisticsDto;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(description = "养护数据统计实体类")
public class MaintainDto {

    @ApiModelProperty("统计字段")
    private MainStatisticsDto statistics;

    @ApiModelProperty("管理中心巡查覆盖率")
    private List<MainOrgCoverages> orgCoverages;

    @ApiModelProperty("路面")
    private MainRoadDto road;

    @ApiModelProperty("桥梁")
    private MainClassDto bridge;

    @ApiModelProperty("隧道")
    private MainClassDto tunnel;
}
