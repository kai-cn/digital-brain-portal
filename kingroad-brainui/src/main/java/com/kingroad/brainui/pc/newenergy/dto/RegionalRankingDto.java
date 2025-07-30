package com.kingroad.brainui.pc.newenergy.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@ApiModel("新能源车-区域排名")
public class RegionalRankingDto {

    @ApiModelProperty("路段/收费站/服务区")
    private String crossName;

    @ApiModelProperty("断面")
    private String fractureFace;

    @ApiModelProperty("管理中心")
    private String orgName;

    @ApiModelProperty("车流(辆)")
    private String flow;
}
