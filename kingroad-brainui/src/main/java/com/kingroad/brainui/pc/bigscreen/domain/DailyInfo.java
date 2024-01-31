package com.kingroad.brainui.pc.bigscreen.domain;

import com.kuiren.common.mybatis.util.GenerateUUID;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import tk.mybatis.mapper.annotation.KeySql;

import javax.persistence.Id;
import javax.persistence.Table;
import java.sql.Timestamp;

/**
 * DailyInfo Description
 *
 * @author Alec
 * @date 2024-01-24 10:34
 */
@ApiModel(value = "DailyInfo", description = "日报")
@Data
@AllArgsConstructor
@Table(name = "fxframe.t_daily_info")
public class DailyInfo implements java.io.Serializable {

    private static final long serialVersionUID = -5733003502141031507L;

    @Id
    @KeySql(genId = GenerateUUID.class)
    @ApiModelProperty(value = "id")
    private String id;

    @ApiModelProperty(value = "日期")
    private String dateStr;

    @ApiModelProperty(value = "总流量")
    private Integer carFlow;

    @ApiModelProperty(value = "入口流量")
    private Integer carFlowIn;

    @ApiModelProperty(value = "出口流量")
    private Integer carFlowOut;

    private String carFlowRate;

    @ApiModelProperty(value = "收费站拥堵次数")
    private Integer tollCongestions;

    @ApiModelProperty(value = "收费站拥堵描述")
    private String tollCongestionDesc;

    @ApiModelProperty(value = "收费站拥堵列表json")
    private String tollCongestionJson;

    @ApiModelProperty(value = "收费封闭事件次数")
    private Integer tollEvents;

    @ApiModelProperty(value = "收费封闭描述")
    private String tollDesc;

    @ApiModelProperty(value = "收费站封闭列表json")
    private String tollJson;

    @ApiModelProperty(value = "道路拥堵事件次数")
    private Integer roadCongestions;

    @ApiModelProperty(value = "道路拥堵描述")
    private String roadCongestionDesc;

    @ApiModelProperty(value = "道路拥堵列表json")
    private String roadCongestionJson;

    @ApiModelProperty(value = "交通事故事件次数")
    private Integer trafficEvents;

    @ApiModelProperty(value = "交通事故描述")
    private String trafficDesc;

    @ApiModelProperty(value = "交通事故json")
    private String trafficJson;

    private Timestamp createTime;

    private Timestamp updateTime;

    public DailyInfo()
    {

    }

}
