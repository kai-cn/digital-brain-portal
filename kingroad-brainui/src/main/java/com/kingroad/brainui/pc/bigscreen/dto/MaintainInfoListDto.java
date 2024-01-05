package com.kingroad.brainui.pc.bigscreen.dto;

import com.kingroad.brainui.pc.cacheentity.business.inside.MainStatisticsDto;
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
