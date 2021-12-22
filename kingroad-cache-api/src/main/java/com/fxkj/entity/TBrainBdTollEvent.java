package com.fxkj.entity;
/*
 * @ Author hu
 * @ Version 1.0.0
 * @ Date 2021/10/21
 * @ Description 百度接口数据
 */

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@JsonIgnoreProperties(ignoreUnknown = true)
@Entity
@Table(name = "t_brain_bd_toll_event")
public class  TBrainBdTollEvent {

	@Id
	@JsonProperty("id")
    private String id;
	//站点组ID
    @JsonProperty("groupId")
    private String groupId;
    //站点组名称
    @JsonProperty("groupName")
    private String groupName;
    //站点组类型(1-主线收费站，2-互通收费站，3-服务区)
    @JsonProperty("groupStationType")
    private String groupStationType;
	//开始时间（时间戳）
	@JsonFormat(pattern="yyyy-MM-dd HH:mm:ss",timezone = "GMT+8")
    @JsonProperty("startTime")
    private Date startTime;
    //事件ID
    @JsonProperty("eventId")
    private String eventId;
    //拥堵类型(1-入口排队，2-出口排队，3-主线拥堵，4-外部路拥堵)
    @JsonProperty("congestType")
    private Integer congestType;
    //拥堵指数
    @JsonProperty("congestIndex")
    private Double congestIndex;
    //拥堵距离km
    @JsonProperty("congestLength")
    private BigDecimal congestLength;
    //平均速度km/h
    @JsonProperty("speed")
    private Double speed;
    //拥堵持续时间min
    @JsonProperty("duration")
    private String duration;
    //预警描述
    @JsonProperty("alarmDescription")
    private String alarmDescription;
    //疏导建议
    @JsonProperty("diversionAdvice")
    private String diversionAdvice;
    //拥堵变化情况(1-发生拥堵,2-拥堵减缓,3-拥堵加剧)
    @JsonProperty("continueCongestStatus")
    private Integer continueCongestStatus;
    //站点类型(1-主线收费站，2-互通收费站，3-服务区)
    @JsonProperty("stationType")
    private Integer stationType;
    //站点名称
    @JsonProperty("stationName")
    private String stationName;
    //道路名称
    @JsonProperty("roadName")
    private String roadName;
    //拥堵事件位置点坐标
    @JsonProperty("location")
    private String location;
    //道路方向
    @JsonProperty("directionName")
    private String directionName;
    //站点开通关闭情况(1-开通，2-关闭)
    @JsonProperty("onOff")
    private Integer onOff;
    //站点出入口信息(1-入口，2-出口)
    @JsonProperty("inOut")
    private Integer inOut;
    //责任辖区
    @JsonProperty("congestArea")
    private String congestArea;
    //link的拥堵状态(依次对于的拥堵等级为1-4，同一段用“,”分割，多段用”;”分割，务必排序)
    @JsonProperty("linkStates")
    private String linkStates;
    //创建时间
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss",timezone = "GMT+8")
    @JsonProperty("createTime")
    private LocalDateTime createTime;
}
