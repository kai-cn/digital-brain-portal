package com.kingroad.brainui.pc.servicearea.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 服务区昨日营收
 * @author yf
 * @date 2021/12/15
 */
@Data
@ApiModel(description = "服务区昨日营收")
public class ServiceAreaRevenueDto extends BaseDto{

    @ApiModelProperty("昨日营业额")
    private Long cashYesterday;

    @ApiModelProperty("昨日营业额排名")
    private Integer cashYesterdayRank;

}
