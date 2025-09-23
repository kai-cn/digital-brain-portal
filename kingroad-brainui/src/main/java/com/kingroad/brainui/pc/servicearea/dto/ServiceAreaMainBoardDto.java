package com.kingroad.brainui.pc.servicearea.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author yf
 * @date 2021/12/18
 */
@Data
@ApiModel("服务区")
public class ServiceAreaMainBoardDto extends BaseDto{

    @ApiModelProperty("预警状态，0:正常，1：封闭，2:拥堵预警，3:火灾预警,4:管制")
    private Integer warnStatus;

    @ApiModelProperty("状态 0: 未停放两客一危  1：停放两客一危")
    private Integer vehicleStatus;

    @ApiModelProperty("昨日营业额排名")
    private Integer cashYesterdayRank;

    @ApiModelProperty("营业额排名类型，-1:数据不存在或排名参数错误 1: 1-3名， 2: 4-10名， 3: 11-最后")
    private Integer rankType;

    @ApiModelProperty("满意度")
    private String satisfaction;

    @ApiModelProperty("类型 默认1, 1: 100%, 2: [90%, 100%), 3: [80%, 90%), 4: [70%, 80%), 5: <70%")
    private Integer satisfactionType;

    @ApiModelProperty("当日流量排名")
    private Integer carFlowRank;

    public Integer getRankType() {
        if(this.cashYesterdayRank != null){
            if(1 <= this.cashYesterdayRank && this.cashYesterdayRank <= 3){
                rankType = 1;
            }
            if(4 <= this.cashYesterdayRank && this.cashYesterdayRank <= 10){
                rankType = 2;
            }
            if(this.cashYesterdayRank >= 11){
                rankType = 3;
            }
        }
        return rankType == null || rankType == 0 ? -1 : rankType;
    }

    public void setRankType(Integer rankType) {
        this.rankType = rankType;
    }

    private Integer rankJt;
    private Integer rankGy;
    private Integer rankZx;
}
