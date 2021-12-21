package com.fxkj.entity;

import lombok.Data;

import java.math.BigDecimal;

/**
 * 每个月的投资金额
 * @author yashon
 * @description TODO
 * @date 2021-12-16 9:40
 */
@Data
public class EveryMonthInvestmentVo {
    /**
     * 月份
     */
    private String month;
    /**
     * 每个月对应的投资金额
     */
    private BigDecimal money;
}
