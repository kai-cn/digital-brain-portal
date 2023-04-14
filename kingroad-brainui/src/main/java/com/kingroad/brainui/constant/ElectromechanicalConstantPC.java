package com.kingroad.brainui.constant;
/**
 * PC端数字大脑redis用HASH常量池
 * @author jiaokunpeng
 * @date 2021年12月15日
 */
public interface ElectromechanicalConstantPC {
	/**
	 * hash缓存key名称常量
	 */


	/**收费站基础信息*/
	static final String TOLL_CACHE = "TOLL_CACHE";

	/**收费站基础信息*/
	static final String CACHE_TOLLAGE_INFO = "CACHE_TOLLAGE_INFO";

	/**收费站当日客车货车流量信息*/
	static final String CACHE_TOLLAGE_DAY_FLOW = "CACHE_TOLLAGE_DAY_FLOW";

	/**收费站拥堵统计信息*/
	static final String CACHE_TOLLAGE_YD_TOATL = "CACHE_TOLLAGE_YD_TOATL";

	/**收费站封闭统计信息*/
	static final String CACHE_TOLLAGE_CLOSE_TOTAL = "CACHE_TOLLAGE_CLOSE_TOTAL";

	/**春运保障收费站信息*/
	static final String TOLL_FOCUS_CACHE = "TOLL_FOCUS_CACHE";

	/**收费站当日客车货车流量信息*/
	static final String CACHE_TOLL_FEE = "CACHE_TOLL_FEE";

	/**收费站管理中心昨日实得收费*/
	static final String CACHE_FEE = "CACHE_FEE";

	/**收费站各管理中心昨日实得收费排名*/
	static final String CACHE_MANAGE_YESTERDAY_OBTAIN_FEE_SECTION = "CACHE_MANAGE_YESTERDAY_OBTAIN_FEE_SECTION";

	/**收费站各路段昨日实得收费排名*/
	static final String CACHE_SECTION_YESTERDAY_OBTAIN_FEE_SECTION = "CACHE_SECTION_YESTERDAY_OBTAIN_FEE_SECTION";

	/**路段信息*/
	static final String SECTION_CACHE = "SECTION_CACHE";

	/**路段当日流量*/
	static final String SECTION_TODAY_FLOW_CACHE = "SECTION_TODAY_FLOW_CACHE";

	/**路段当日事故量*/
	static final String SECTION_TODAY_ACCIDENT_CACHE = "SECTION_TODAY_ACCIDENT_CACHE";

	/**路段昨日收费*/
	static final String SECTION_YESTERDAY_FEES_CACHE = "SECTION_YESTERDAY_FEES_CACHE";

	/**路段昨日第一数据*/
	static final String SECTION_YESTERDAY_FIRST_CACHE = "SECTION_YESTERDAY_FIRST_CACHE";

	/**省界、地市流量排名*/
	static final String TOP_FLOW_CACHE = "TOP_FLOW_CACHE";

	/**道路监控点资源信息*/
	static final String MONITOR_RESOURCE_LANE = "MONITOR_RESOURCE_LANE";

	/**安监数据统计 救援实时统计数据*/
	static final String CACHE_SAFETY_SUPERVISION = "CACHE_SAFETY_SUPERVISION";

	/**救援详细信息*/
	static final String CACHE_RESCUE_DETAIL = "CACHE_RESCUE_DETAIL";

	/**救援车辆信息*/
	static final String CACHE_RESCUE_CAR = "CACHE_RESCUE_CAR";

	/**养护数据统计*/
	static final String CACHE_MAINTAIN = "CACHE_MAINTAIN";

	/**养护详细信息*/
	static final String CACHE_MAINTAIN_DETAIL = "CACHE_MAINTAIN_DETAIL";

	/**养护巡查车辆*/
	static final String CACHE_MAINTAIN_CAR = "CACHE_MAINTAIN_CAR";

	/**养护巡查路线*/
	static final String CACHE_MAINTAIN_ROUTE = "CACHE_MAINTAIN_ROUTE";

	/**机电数据统计*/
	static final String CACHE_ELECTROMECHANICAL = "CACHE_ELECTROMECHANICAL";

	/**机电详细信息*/
	static final String CACHE_ELECTROMECHANICAL_DETAIL = "CACHE_ELECTROMECHANICAL_DETAIL";

	/**机电巡查车辆*/
	static final String CACHE_ELECTROMECHANICAL_CAR = "CACHE_ELECTROMECHANICAL_CAR";

	/**服务区预警状态*/
	static final String CACHE_SERVICE_STATUS = "CACHE_SERVICE_STATUS";

	/**服务区信息*/
	static final String SERVICE_AREA_CACHE = "SERVICE_AREA_CACHE";

	/**服务区收银*/
	static final String CACHE_SERVICE_CASH_YESTERDAY_WEEK = "CACHE_SERVICE_CASH_YESTERDAY_WEEK";

	/**服务区满意度及投诉*/
	static final String CACHE_SERVICE_EVALUATE = "CACHE_SERVICE_EVALUATE";

	/**服务区能源*/
	static final String CACHE_SERVICE_ENERGY = "CACHE_SERVICE_ENERGY";

	/**两客一危*/
	static final String CACHE_SERVICE_AB_VEHICLE = "CACHE_SERVICE_AB_VEHICLE:CACHE_SERVICE_AB_VEHICLE_";

	static final String CACHE_SERVICE_UNLATERAL_DAY_CAR_FLOW_COPY = "CACHE_SERVICE_UNLATERAL_DAY_CAR_FLOW_COPY_";

	/**服务区当日车流排名*/
	static final String CACHE_SERVICE_DAY_CAR_FLOW_RANK_COPY = "CACHE_SERVICE_DAY_CAR_FLOW_RANK_COPY";

	/**服务区当日车流排名(权限拆分)*/
	static final String CACHE_SERVICE_DAY_CAR_FLOW_RANK_SECTION = "CACHE_SERVICE_DAY_CAR_FLOW_RANK_SECTION";

	/**服务区昨日车流排名*/
	static final String CACHE_SERVICE_YESTERDAY_CAR_FLOW_RANK_NEW = "CACHE_SERVICE_YESTERDAY_CAR_FLOW_RANK_NEW";

	/**服务区昨日车流排名(权限拆分)*/
	static final String CACHE_SERVICE_YESTERDAY_CAR_FLOW_RANK_SECTION = "CACHE_SERVICE_YESTERDAY_CAR_FLOW_RANK_SECTION";

	/**服务区日流量信息*/
	static final String SERVICE_AREA_FLOW = "SERVICE_AREA_FLOW";

	/**收费站车道总数*/
	static final int TOLL_LANE_NUMBER = 2087;

	/**管理里程*/
	static final String CACHE_MANAGE_MILEAGE = "CACHE_MANAGE_MILEAGE";
	/**救援大队*/
	static final String CACHE_RESCUE_BRIGADE = "CACHE_RESCUE_BRIGADE";
	/**待命人车*/
	static final String CACHE_STANDBY_CAR_AND_PERSON = "CACHE_STANDBY_CAR_AND_PERSON";
	/**救援人员构成*/
	static final String CACHE_RESCUE_PERSON_COMPOSE = "CACHE_RESCUE_PERSON_COMPOSE";
	/**救援车辆构成*/
	static final String CACHE_RESCUE_CAR_COMPOSE = "CACHE_RESCUE_CAR_COMPOSE";
	/**救援工单概况*/
	static final String CACHE_RESCUE_WORK_ORDER_SUMMARY = "CACHE_RESCUE_WORK_ORDER_SUMMARY";

	/**
	 * 频发时段统计
	 */
	String CACHE_FREQUENT_TIME_COUNT = "CACHE_FREQUENT_TIME_COUNT";

	/**
	 * 救援处理时长分布
	 */
	String CACHE_RESCUE_DURATION_DISTRIBUTION = "CACHE_RESCUE_DURATION_DISTRIBUTION";

	/**
	 * 重大救援事件类型
	 */
	String CACHE_MAJOR_RESCUE_EVENTS = "CACHE_MAJOR_RESCUE_EVENTS";

	/**
	 * 事件车辆类型构成
	 */
	String CACHE_ACCIDENT_COUNT_BY_CAR = "CACHE_ACCIDENT_COUNT_BY_CAR";

	/**
	 * 频发路段统计
	 */
	String CACHE_FREQUENT_SECTION_COUNT = "CACHE_FREQUENT_SECTION_COUNT";

	/**养护施工*/
	String CACHE_MAINTAIN_CONSTRUCTION = "CACHE_MAINTAIN_CONSTRUCTION";

	/**养护方案金额分布*/
	String CACHE_MAINTAIN_PLAN = "CACHE_MAINTAIN_PLAN";

	/**历史养护投入*/
	String CACHE_MAINTAIN_INVESTMENT = "CACHE_MAINTAIN_INVESTMENT";

	/**日常资金统计*/
	String CACHE_EQUIPMENT_FUND = "CACHE_EQUIPMENT_FUND";

	/**专项统计*/
	String CACHE_EQUIPMENT_SPECIAL = "CACHE_EQUIPMENT_SPECIAL";

	/**
	 * cms jsession
	 */
	String CMS_JSESSION = "CMS_JSESSION";

	/**权限**/
	static final String PERMISSION_LW = "LW";
	static final String PERMISSION_JT = "JT";
	static final String PERMISSION_GY = "GY";
	static final String PERMISSION_GLZX = "GLZX";

	String CACHE_SERVICE_SATISFACTION = "CACHE_SERVICE_SATISFACTION";

	/** 动环隧道告警缓存 */
	String CACHE_TUNNEL_DYNAMIC_ALARM = "CACHE_TUNNEL_DYNAMIC_ALARM";

	/** 动环隧道详情 */
	String CACHE_TUNNEL_DYNAMIC_DETAIL = "CACHE_TUNNEL_DYNAMIC_DETAIL:";
}
