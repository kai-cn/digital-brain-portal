package com.fxkj.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.common.collect.Lists;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Data
@JsonIgnoreProperties({ "weekOfYear", "year", "operDate", "serviceAreaName", "serviceAreaCode" })
public class DailyBusinessDo {
    private BigDecimal cashYesterday;
    private int cashYesterdayRank;
    private List<DayAndMoney> lastYearWeek;
    private List<DayAndMoney> currentYearWeek;

    private String serviceAreaCode;
    private String serviceAreaName;
    private Date operDate;
    private int weekOfYear;
    private int year;
    @JsonProperty("rank_JT")
    private int rankJT;
    @JsonProperty("rank_GY")
    private int rankGY;
    @JsonProperty("rank_ZX")
    private int rankZX;

    public static class DayAndMoney{
        private String day;
        private BigDecimal money;

        public String getDay() {
            return day;
        }

        public void setDay(String day) {
            this.day = day;
        }

        public BigDecimal getMoney() {
            return money;
        }

        public void setMoney(BigDecimal money) {
            this.money = money;
        }

        public DayAndMoney(){

        }

        public DayAndMoney(String day, BigDecimal money){
            this.day = day;
            this.money = money;
        }
    }

    public DailyBusinessDo(String serviceAreaCode, BigDecimal cashYesterday){
        this.serviceAreaCode = serviceAreaCode;
        this.cashYesterday = cashYesterday;
    }

    public DailyBusinessDo(){
        this.lastYearWeek = Lists.newArrayList();
        this.currentYearWeek = Lists.newArrayList();
    }
}
