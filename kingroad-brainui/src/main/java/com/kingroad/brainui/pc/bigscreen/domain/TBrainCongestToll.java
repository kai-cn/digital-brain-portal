package com.kingroad.brainui.pc.bigscreen.domain;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import lombok.Data;

import javax.persistence.Table;

/**
  * TBrainCongestToll Description
  * 
  * @author Alec
  * @date 2025-04-15 15:24  
  */
    
/**
 * 收费站拥堵数据
 */
@Data
@Table(name = "lwxxh.t_brain_congest_toll")
public class TBrainCongestToll implements Serializable {
    /**
    * 主键
    */
    private Integer id;

    /**
    * 数据来源(gd-高德)
    */
    private String dataType;

    /**
    * 事件ID
    */
    private String eventId;

    /**
    * 收费站编码
    */
    private String tollCode;

    /**
    * 收费站名称
    */
    private String tollName;

    /**
    * 所属管理中心机构编码
    */
    private String orgCode;

    /**
    * 所属管理中心机构名称
    */
    private String orgName;

    /**
    * 拥堵长度(米)
    */
    private Integer congestLength;

    /**
    * 拥堵数量
    */
    private Integer congestCount;

    /**
    * 拥堵时长(分钟)
    */
    private Integer congestDuration;

    /**
    * 拥堵开始时间
    */
    private Date startTime;

    /**
    * 拥堵结束时间
    */
    private Date endTime;

    /**
    * 出入口信息(1-入口, 2-出口)
    */
    private String inOut;

    /**
    * 高速方向，例如"广州方向"
    */
    private String directionDesc;

    /**
    * 道路拥堵状态(1-轻微, 2-一般, 3-严重, 4-特别严重, 5-重大)
    */
    private String state;

    /**
    * 平均速度km/h
    */
    private BigDecimal speed;

    /**
    * 拥堵描述
    */
    private String alarmDescription;

    /**
    * 最大拥堵长度(米)
    */
    private Integer maxCongestLength;

    /**
    * 最严重拥堵状态(1-轻微, 2-一般, 3-严重, 4-特别严重, 5-重大)
    */
    private String maxState;

    /**
    * 数据更新时间
    */
    private Date updateTime;

    /**
    * 是否发布(0-否, 1-是)
    */
    private String isPublish;

    /**
    * 是否跟源数据保持一致(0-否, 1-是)
    */
    private String isUnify;

    /**
    * 是否准确(0-否, 1-是)
    */
    private String isAccurate;

    /**
    * 原因分类
    */
    private String reasonType;

    /**
    * 具体原因
    */
    private String reason;

    /**
    * 填报时间
    */
    private Date fillTime;

    /**
    * 填报单位
    */
    private String fillOrg;

    /**
    * 填报状态(1已填报）
    */
    private String fillStatus;

    /**
    * 备注
    */
    private String remark;

    private static final long serialVersionUID = 1L;
}