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
 * @date 2022/4/16 14:41
 **/
@Data
@ApiModel("养护信息")
public class MaintainInfoListDto {

    @ApiModelProperty("养护维修作业点")
    private List<MaintainInfoDto> maintainInfoList;

    @ApiModelProperty("统计字段")
    private MainStatisticsDto statistics;
}
