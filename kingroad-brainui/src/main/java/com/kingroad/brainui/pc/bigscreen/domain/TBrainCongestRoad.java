package com.kingroad.brainui.pc.bigscreen.domain;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import lombok.Data;

import javax.persistence.Table;

/**
  * TBrainCongestRoad Description
  * 主线拥堵数据
  * @author Alec
  * @date 2025-04-15 15:24  
  */
@Data
@Table(name = "lwxxh.t_brain_congest_road")
public class TBrainCongestRoad implements Serializable {
    private static final long serialVersionUID = -5668336209045473513L;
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
    * 路线编号
    */
    private String roadCode;

    /**
    * 路线名称
    */
    private String roadName;

    /**
    * 路段编码
    */
    private String sectionCode;

    /**
    * 路段名称
    */
    private String sectionName;

    /**
    * 所属管理中心机构编码
    */
    private String orgCode;

    /**
    * 所属管理中心机构名称
    */
    private String orgName;

    /**
    * 方向(0-上行, 1-下行)
    */
    private String direction;

    /**
    * 拥堵长度(米)
    */
    private Integer congestLength;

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
    * 平均速度km/h
    */
    private BigDecimal speed;

    /**
    * 拥堵趋势(1-拥堵, 2-趋向严重, 3-趋向疏通)
    */
    private String trend;

    /**
    * 道路拥堵状态(2-缓行, 3-拥堵, 4-严重拥堵)
    */
    private String state;

    /**
    * 拥堵起点
    */
    private String startAddress;

    /**
    * 拥堵起点经纬度
    */
    private String startPoint;

    /**
    * 起点桩号
    */
    private String startPileNo;

    /**
    * 拥堵起点路线编号
    */
    private String startRoadCode;

    /**
    * 拥堵起点方向
    */
    private String startDirection;

    /**
    * 拥堵终点
    */
    private String endAddress;

    /**
    * 拥堵终点经纬度
    */
    private String endPoint;

    /**
    * 终点桩号
    */
    private String endPileNo;

    /**
    * 拥堵终点路线编号
    */
    private String endRoadCode;

    /**
    * 拥堵终点方向
    */
    private String endDirection;

    /**
    * 最大拥堵长度(米)
    */
    private Integer maxCongestLength;

    /**
    * 最严重拥堵状态(2-缓行, 3-拥堵, 4-严重拥堵)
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

}