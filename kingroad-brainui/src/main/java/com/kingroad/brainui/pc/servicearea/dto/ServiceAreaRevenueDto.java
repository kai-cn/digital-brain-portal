package com.kingroad.brainui.pc.servicearea.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 服务区昨日营收
 * @author yf
 * @date 2021/12/15
 */
@Data
@ApiModel(description = "服务区昨日营收")
public class ServiceAreaRevenueDto extends BaseDto{

    @ApiModelProperty("昨日营业额")
    private BigDecimal cashYesterday;

    @ApiModelProperty("昨日营业额排名")
    private Integer cashYesterdayRank;

    @ApiModelProperty("类型，0:数据不存在或排名参数错误 1: 1-3名， 2: 4-10名， 3: 11-最后")
    private Integer type;


    public Integer getType() {
        if(this.cashYesterdayRank != null){
            if(1 <= this.cashYesterdayRank && this.cashYesterdayRank <= 3){
                type = 1;
            }
            if(4 <= this.cashYesterdayRank && this.cashYesterdayRank <= 10){
                type = 2;
            }
            if(this.cashYesterdayRank >= 11){
                type = 3;
            }
        }
        return type == null ? new Integer(0) : type;
    }

    public Integer setType(Integer type){
        return type;
    }

}
