package com.fxkj.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class PlanTypeDto {

    //分类名
    private String typeName;
    //金额
    private BigDecimal amount;
    //占比(小数)
    private String proportion;
}
