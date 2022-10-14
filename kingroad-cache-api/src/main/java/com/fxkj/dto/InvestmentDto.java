package com.fxkj.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class InvestmentDto {

    //年份
    private String year;
    //金额（单位万元）
    private BigDecimal amount;
}
