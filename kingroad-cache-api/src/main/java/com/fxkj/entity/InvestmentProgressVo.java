package com.fxkj.entity;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * 投资进度vo
 * @author yashon
 * @description TODO
 * @date 2021-12-16 9:38
 */
@Data
public class InvestmentProgressVo {
    /**
     * 总投资金额
     */
    private BigDecimal totalInvestmentAmount;
    /**
     * 每个月对应的投资金额集合
     */
    private List<EveryMonthInvestmentVo> monthInvestmentAmount;


}
