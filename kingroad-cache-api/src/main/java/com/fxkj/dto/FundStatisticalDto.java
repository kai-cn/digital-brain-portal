package com.fxkj.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class FundStatisticalDto {

    // 年月
    private String dateTime;

    // 计划资金
    private BigDecimal planFunding;

    //实际使用资金
    private BigDecimal actualUse;
}
