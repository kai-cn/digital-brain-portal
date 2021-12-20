package com.fxkj.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

import java.math.BigDecimal;

@Data
@JsonIgnoreProperties({ "serviceAreaCode"})
public class ServiceEnergyDo {
    private String serviceAreaCode;
    private int chargPileNum;
    private int tankNum;
    private BigDecimal chargPileAmount;
    private BigDecimal tankAmount;
}
