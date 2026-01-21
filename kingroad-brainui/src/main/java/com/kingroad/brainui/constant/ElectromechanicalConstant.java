package com.kingroad.brainui.constant;
/**
 * 机电展常量池
 * @author Qiuchen
 * @date 2021年3月24日
 */
public interface ElectromechanicalConstant {
	/*
	 * hash缓存key名称常量
	 */
	/** 卡口缓存key名 */
	String CROSS_HASH_CACHE_KEY = "CROSS_CACHE";
	/** 门架缓存key名 */
	String GANTRY_HASH_CACHE_KEY = "GANTRY_CACHE";
	/** 收费站缓存key名 */
	String TOLL_HASH_CACHE_KEY = "TOLL_CACHE";
	/** 服务区缓存key名 */
	String SERVER_AREA_HASH_CACHE_KEY = "SERVICE_AREA_CACHE";
	/** 隧道缓存key名 */
	String CACHE_TUNNEL = "CACHE_TUNNEL";
	/** 相邻门架缓存key名 */
	String GANTRY_RELATION_HASH_CACHE_KEY = "GANTRY_RELATION_CACHE";
	/** 门架最小路径缓存key名 */
	String GANTRY_MIN_RELATION_HASH_CACHE_KEY = "GANTRY_MIN_RELATION_CACHE";
	/** 车型信息缓存key名 */
	String VEHICLE_TYPE_HASH_CACHE_KEY = "VEHICLE_TYPE_CACHE";
	/** 收费站关闭统计缓存key名 */
	String TOLL_CLOSE_STATIC_HASH_CACHE_KEY = "CACHE_OTHERS_TOLL";
	/** 车道关闭统计缓存key名 */
	String LANE_CLOSE_STATIC_HASH_CACHE_KEY = "CACHE_OTHERS_LANE";
	/** 总车流金额缓存key名 */
	String CAR_FLOW_ALL_HASH_CACHE_KEY = "CACHE_ALL_CAR_FLOW";
	/** 目前车流量 */
	String CACHE_CURRENT_CAR_FLOW = "CACHE_CURRENT_CAR_FLOW";
	/** 收费站信息缓存key名 */
	String CACHE_TOLLAGE_INFO = "CACHE_TOLLAGE_INFO";
	/** 收费站信息缓存key名（新） */
	String CACHE_TOLL_INFO = "CACHE_TOLL_INFO";
	/** 当日收费参考金额缓存key名 */
	String CACHE_TOLLAGE_FEE = "CACHE_TOLLAGE_FEE";
	/** 收费站车流量缓存key名 */
	String CACHE_TOLLAGE_CAR_FLOW = "CACHE_TOLLAGE_CAR_FLOW";
	/** 车道状态缓存key名 */
	String CACHE_TOLLAGE_LANE_STATUS = "CACHE_TOLLAGE_LANE_STATUS";
	/** 车牌号_颜色code缓存key名 */
	String TRAILS_CACHE = "TRAILS_CACHE";
	/** 车道救援缓存key名 */
	String CACHE_OTHERS_HELP = "CACHE_OTHERS_HELP";
	/** 施工缓存key名 */
	String CACHE_OTHERS_CONS = "CACHE_OTHERS_CONS";
	/** 排障缓存key名 */
	String CACHE_OTHERS_HITCH = "CACHE_OTHERS_HITCH";
	/** 排障队伍缓存key名 */
	String CACHE_HITCH_INFO = "CACHE_HITCH_INFO";
	/** 求助求援缓存key名 */
	String CACHE_HELP_INFO = "CACHE_HELP_INFO";
	/** 断面预警缓存key名 */
	String CACHE_WARN_INFO = "CACHE_WARN_INFO";
	/** 拥堵预警缓存key名 */
	String CACHE_AREA_PUB = "CACHE_AREA_PUB";
	/** 疲劳驾驶缓存key名 */
	String CACHE_TIRED = "CACHE_TIRED";
	/** 超速驾驶缓存key */
	String CACHE_SPEED = "CACHE_SPEED";
	/** 车辆有入无出缓存key */
	String CACHE_NO_OUT = "CACHE_NO_OUT";
	/** 流量排名缓存key */
	String CACHE_FLOW_RANK = "CACHE_FLOW_RANK";
	/** 异常隐患车辆缓存key名 */
	String CACHE_ABNORMAL_LATENT = "CACHE_ABNORMAL_LATENT";
	/** 重点车流量缓存key名 */
	String CACHE_SPECIAL_CAR_FLOW = "CACHE_SPECIAL_CAR_FLOW";
	/** 车流量变化情况缓存key名 */
	String CACHE_FLOW_TREND = "CACHE_FLOW_TREND";
	/** 收费站车型统计缓存key前缀名 */
	String CACHE_TOLLAGE_CAR_TYPE_FLOW = "CACHE_TOLLAGE_CAR_TYPE_FLOW";
	/** 收费站车道流量缓存key前缀名 */
	String CACHE_TOLLAGE_LANE_FLOW = "CACHE_TOLLAGE_LANE_FLOW";
	/** 相邻门架路线缓存key名 */
	String GANTRY_RELATION_PATH_CACHE = "GANTRY_RELATION_PATH_CACHE";
	/** 救援工单详情缓存key名 */
	String CACHE_HELP_DETAILS = "CACHE_HELP_DETAILS";
	/** 路段缓存key 名 */
	String SECTION_CACHE = "SECTION_CACHE";

	String SECTION_LWSF_CACHE = "CACHE_SECTION_DETAIL_LWSF";

	/**
	 * 路段设施
	 */
	String SECTION_ASSETS_CACHE = "SECTION_ASSETS_CACHE";
	String CACHE_SECTION_PATH = "CACHE_SECTION_PATH";
	/** 收费站拥堵缓存key名 */
	String CACHE_TOLL_RAMP_CON_RANK = "CACHE_TOLL_RAMP_CON_RANK";
	/** 车流量缓存key名 */
	String CACHE_CAR_FLOW = "CACHE_CAR_FLOW";
	/** 高德路线拥堵缓存key名 */
	String CACHE_GD_YD = "CACHE_GD_YD";
	/** 高德交通事件缓存key名 */
	String CACHE_GD_CON = "CACHE_GD_CON";
	/** 服务区当前两客一危车流量缓存key名 */
	String CACHE_SERVICE_SPECIAL_FLOW = "CACHE_SERVICE_SPECIAL_FLOW";
	/** 服务区当日车流量缓存key名 */
	String CACHE_SERVICE_DAY_FLOW = "CACHE_SERVICE_DAY_CAR_FLOW";
	/** 服务区当前车流量缓存key名 */
	String CACHE_SERVICE_NOW_FLOW = "CACHE_SERVICE_NOW_CAR_FLOW";

	/** 动环检测数据缓存key名 */
	String TOLL_DYNAMIC_HASH_CACHE_KEY = "CACHE_TOLL_DYNAMIC_DATA";
	/** 收费站监控数据缓存key名 */
	String TOLL_CACHE_HASH_CACHE_KEY = "TOLL_CACHE";
	String CACHE_TOLL_HIK_RESOURCE = "CACHE_TOLL_HIK_RESOURCE";
	/** 服务区监控数据缓存key名 */
	String SERVICE_AREA_CACHE_HASH_CACHE_KEY = "SERVICE_AREA_CACHE";
	String CACHE_SERVICE_HIK_RESOURCE = "CACHE_SERVICE_HIK_RESOURCE";
	/**
	 * 服务区附属信息缓存
	 */
	String CACHE_SERVICE_SUBSIDIARY = "CACHE_SERVICE_SUBSIDIARY";

	/**
	 * 服务区当日车流量缓存key名——db-serviceareaflow
	 */
	String SERVICE_AREA_NEW_FLOW = "SERVICE_AREA_NEW_FLOW";

	/**
	 * 服务区当日车流量缓存key名——刘胜利
	 */
	String SERVICE_AREA_DAY_NEW_FLOW = "SERVICE_AREA_DAY_NEW_FLOW";

	/** 道路监控数据缓存key名 */
	String MONITOR_RESOURCE_LANE_CACHE = "MONITOR_RESOURCE_LANE";
	/**
	 * 拥堵视频缓存key名（db-hik）
	 */
	String CACHE_SECTION_CONGESTION_VIDEO = "CACHE_SECTION_CONGESTION_VIDEO";

	/**
	 * 重要保障监控数据缓存key名————程荣
	 */
	String CACHE_PRIMARY_ASSURANCE_HIK_RESOURCE = "CACHE_PRIMARY_ASSURANCE_HIK_RESOURCE";

	/** 隧道监控数据缓存key名 */
	String CACHE_TUNNEL_CACHE = "CACHE_TUNNEL";
	String CACHE_SJZT_TUNNEL = "CACHE_SJZT_TUNNEL";
	String CACHE_TUNNEL_VIDEO_CACHE = "CACHE_TUNNEL_HIK_RESOURCE";
	String CACHE_DOUBLE_TUNNEL_HIK_RESOURCE = "CACHE_DOUBLE_TUNNEL_HIK_RESOURCE";
	String CACHE_TUNNEL_EVIDEO_CACHE = "CACHE_TUNNEL_EVENT_MONITOR";
	/** 监控设备名称缓存key名 */
	String MONITOR_RESOURCE_CACHE = "MONITOR_RESOURCE";

	/**
	 * 高速交警监控信息缓存
	 */
	String TRAFFIC_POLICE_ASSETS_CACHE = "TRAFFIC_POLICE_ASSETS_CACHE";

	/**
	 * 高速交警管辖路段信息缓存
	 */
	String TRAFFIC_POLICE_SECTION_CACHE = "TRAFFIC_POLICE_SECTION_CACHE";

	/** 服务区门架信息缓存key名 */
	String GANTRY_RELATION_CACHE = "GANTRY_RELATION_CACHE";

	/** 隧道水池缓存key名 */
	String CACHE_FIREPOOL_INFO = "CACHE_FIREPOOL_INFO";

	/** 求助救援信息 */
	String CACHE_OTHERS_HITCH_LST = "CACHE_OTHERS_HITCH_LST";

	/** 门架流水数据 */
	String GANTRY_FLOW = "GANTRY_FLOW";

	/** 当日异常车辆 */
	String CACHE_AB_VEHICLE = "CACHE_AB_VEHICLE";

	/** 日总通行车量 */
	String CACHE_ALL_DAY_FLOW = "CACHE_ALL_DAY_FLOW";

	/** 月总通行车量 */
	String CACHE_ALL_MON_FLOW = "CACHE_ALL_MON_FLOW";

	/** 单日车流量 */
	String CACHE_PER_DAY_FLOW = "CACHE_PER_DAY_FLOW";

	/** 月日车流量 */
	String CACHE_MON_AVER_FLOW = "CACHE_MON_AVER_FLOW";

	/** 节日车流量 */
	String CACHE_HOL_DAY_FLOW = "CACHE_HOL_DAY_FLOW";

	/** 车流量 */
	String CACHE_VEHICLE_FLOW = "CACHE_VEHICLE_FLOW";
	/** 门架抓拍流水情况 */
	String LEATEST_WEEK_FLOW = "LEATEST_WEEK_FLOW";
	/** 抓拍设备故障情况 */
	String LEATEST_DEVICE_DATA = "LEATEST_DEVICE_DATA";
	/** 异常车辆情况 */
	String CACHE_LEATEST_AB_DATA = "CACHE_LEATEST_AB_DATA";

	/** 服务区两客一危车辆数据 */
	String CACHE_SERVICE_AB_VEHICLE = "CACHE_SERVICE_AB_VEHICLE";





	/*
	 * 卡口，门架，收费站，服务区缓存中名称对应的key值
	 */
	/** 卡口名称的key值 */
	String CROSS_CACHE_NAME_KEY = "nameStr";
	/** 门架名称的key值 */
	String GANTRY_CACHE_NAME_KEY = "gantryName";
	/** 收费站名称的key值 */
	String TOLL_CACHE_NAME_KEY = "tollName";
	/** 服务区名称的key值 */
	String SERVER_AREA_CACHE_NAME_KEY = "serviceName";
	/** 收费站主键值 */
	String TOLL_CACHE_KEY_NAME = "stateCode";
	/** 隧道名称的key值 */
	String TUNNEL_NAME_KEY = "tunnelName";


	/*
	 * 卡口业务唯一标识，门架编号，收费站编码，服务区业务唯一编码在缓存中对应的key值
	 */
	/** 卡口业务唯一标识对应的key值 */
	String CROSS_CACHE_CODE_KEY = "indexCode";
	/** 门架编号对应的key值 */
	String GANTRY_CACHE_CODE_KEY = "gantryCode";
	/** 收费站编码对应的key值 */
	String TOLL_CACHE_CODE_KEY = "tollCode";
	/** 服务区业务唯一编码对应的key值 */
	String SERVER_AREA_CACHE_CODE_KEY = "idCard";


	/** 卡口类型key名 */
	String CROSS_FLAG_TYPE_KEY = "crossFlag";


	/** 流水轨迹轨迹数组key名 */
	String TRAILS_HASH_TRAILSLINE_KEY = "trailsLine";
	/** 流水轨迹轨迹信息门架编号key名 */
	String TRAILS_HASH_GANTRY_CODE_KEY = "gantryCode";
	/** 流水轨迹轨迹信息门架类型key名 */
	String TRAILS_HASH_CROSSING_TYPE_KEY = "crossingType";


	/** 经度key名 */
	String LON_KEY = "longitude";
	/** 维度key名 */
	String LAT_KEY = "latitude";
	/** 门架经度key名 */
	String GANTRY_LON_KEY = "lon";
	/** 门架纬度key名 */
	String GANTRY_LAT_KEY = "lat";


	/*
	 * 卡口类型常量
	 */
	/** 卡口类型 ： 门架类型 */
	String CROSS_FLAG_GANTRY =  "1";
	/** 卡口类型 ： 收费站类型 */
	String CROSS_FLAG_TOLL =  "2";
	/** 卡口类型 ： 服务区类型 */
	String CROSS_FLAG_SERVER_AREA =  "3";
	/** 卡口类型 ： 车牌号类型 */
	String CROSS_FLAG_CAR = "4";
	/** 卡口类型 : 隧道类型 */
	String CROSS_FLAG_TUNNEL = "5";

	String CONTACT = "contact";
	String GASCONTACT = "gasContact";
	String COMPANY = "company";
	String PARENTCOMPANY = "parentCompany";


	/*
	 * 卡口开放 / 关闭 状态常量
	 */
	/** 卡口开放 */
	String CLOSE_CROSS_OPEN = "1";
	/** 卡口关闭 */
	String CLOSE_CROSS_CLOSE = "0";


	/** 金额初始值 */
	String START_TOTAL_FEE = "0.00";


	/*
	 * 车型类型
	 */
	/** 客车车型 */
	String CAR_TYPE_BUS = "1";
	/** 货车车型 */
	String CAR_TYPE_TRUCK = "2";
	/** 作业车车型 */
	String CAR_TYPE_WORK = "3";

	/*
	 * 收费站状态选项卡
	 */
	/** 收费站封闭状态选项卡 */
	String TOLL_STATUS_CLOSE = "1";
	/** 收费站车道封闭状态选项卡 */
	String TOLL_STATUS_LANE_CLOSE = "2";
	/** 收费站拥堵 */
	String TOLL_STATUS_RAMP = "3";
	/** 收费站动环预警 */
	String TOLL_DH_ALARM = "4";


	/*
	 * 门架位置类型
	 */
	/** 起点 */
	String LOCATION_TYPE_BEGIN = "0";
	/** 路上 */
	String LOCATION_TYPE_LOAD = "1";
	/** 终点 */
	String LOCATION_TYPE_END = "2";


	/*
	 * 选项栏类型常量
	 */
	/** 救援类型 */
	String OPTION_TYPE_HELP = "1";
	/** 施工类型 */
	String OPTION_TYPE_CONS = "2";
	/** 排障类型 */
	String OPTION_TYPE_HITCH = "3";


	/*
	 * 大屏首页右二告警类型常量
	 */
	/** 异常车辆类型 */
	String ALARM_TYPE_CAR_EXCEPTION = "1";
	/** 求助求援类型 */
	String ALARM_TYPE_HELP = "2";
	/** 断面警告类型 */
	String ALARM_TYPE_WARN = "4";
	/** 高德拥堵类型 */
	String ALARM_TYPE_GD_YD = "3";
	/** 交通类型 */
	String ALARM_TYPE_TRAFFIC = "5";
	/** 收费站拥堵类型 */
	String ALARM_TYPE_TOLL = "6";
	/** 百度拥堵类型 */
	String ALARM_TYPE_BD_YD = "7";


	/*
	 * 流量类型常量
	 */
	/** 收费站流量 */
	String FLOW_TYPE_TOLL = "1";
	/** 断面流量 */
	String FLOW_TYPE_WARN = "2";
	/** 服务区流量 */
	String FLOW_TYPE_SERVICE_AREA = "3";


	/*
	 * 流量对应的hashkey键名
	 */
	/** 收费站流量类型对应的缓存hashkey值 */
	String FLOW_TYPE_TOLL_CACHE_KEY_NAME = "tolls";
	/** 断面流量类型对应的缓存hashkey值 */
	String FLOW_TYPE_WARN_CACHE_KEY_NAME = "sections";
	/** 服务区流量类型对应的缓存hashkey值 */
	String FLOW_TYPE_SERVICE_AREA_CACHE_KEY_NAME = "services";


	/*
	 * 车流量类型常量
	 */
	/** 车流量类型 入口 */
	String CAR_FLOW_TYPE_IN = "1";
	/** 车流量类型 出口 */
	String CAR_FLOW_TYPE_OUT = "2";


	/** 超速 */
	String SPEEDING_YES = "1";
	/** 正常 */
	String SPEEDING_NO = "0";


	String FULL_DATE_TIME_FORMAT = "yyyy-MM-dd HH:mm:ss";

	String FORMAT_DATE_TIME_FORMAT = "HH:mm";

	String BEFORE_FORMAT_PHONE_CAR_FLOW_DAY = "yyyy-MM-dd";

	String BEFORE_FORMAT_PHONE_CAR_FLOW_MONTH = "yyyy-MM";

	String FORMAT_PHONE_CAR_FLOW_DAY = "MM月dd日";

	String FORMAT_PHONE_CAR_FLOW_MONTH = "MM月";

	String FORMAT_PHONE_CAR_FLOW_MONTH_DAY = "dd日";


	/*
	 * 视频清晰度
	 */
	/** 高清类型 */
	int VIDEO_CLEAR_TYPE = 0;
	/** 标清类型 */
	int VIDEO_NORM_TYPE = 1;

	/** 排序-倒叙 */
	String ORDERBY_DESC = "desc";

	/*
	 * 动环常量
	 */
	/** 门禁开启 */
	String ACCESS_CONTROL_OPEN = "1";
	/** 门禁关闭 */
	String ACCESS_CONTROL_CLOSE = "0";


	/*
	 * 云视频（监控）常量
	 */
	/** 道路监控 */
	String VIDEO_ROAD = "1";
	/** 收费站监控 */
	String VIDEO_TOLL = "2";
	/** 隧道监控 */
	String VIDEO_TUNNEL = "3";
	/** 服务区监控 */
	String VIDEO_SERVICE = "4";

	String VIDEO_DOUBLE_TUNNEL = "5";
	// 重点保障监控资源
	String VIDEO_PRIMARY_ASSURANCE = "6";

	/**
	 * 服务区
	 */
	String SERVICE = "4";

	/**
	 * 桥梁
	 */
	String BRIDGE = "5";

	/**
	 * 情报板
	 */
	String BOARD = "6";

	/**
	 * 门架
	 */
	String GANTRY = "7";

	/** 机构 */
	String MANAGE_CENTER_ORG_CACHE = "MANAGE_CENTER_ORG_CACHE";
	/** 服务区 */
	String SERVICE_AREA_CACHE = "SERVICE_AREA_CACHE";
	/** 收费站 */
	String TOLL_CACHE = "TOLL_CACHE";
	/** 省界 */
	String BOUNDARY_GANTRY_CACHE = "BOUNDARY_GANTRY_CACHE";
	/** 门架 */
	String GANTRY_CACHE = "GANTRY_CACHE";
	/** 昨日简报-车流量 */
	String CACHE_FLOW_BULLETIN = "CACHE_FLOW_BULLETIN";

	/** 定位车辆*/
	String LOCATION_PLATFORM_EQUIPMENT = "LOCATION_PLATFORM_CACHE";

	/** 百度拥堵路段*/
	String CACHE_BD_YD = "CACHE_BD_YD";
	/** 百度拥堵路段-新 */
	String CACHE_SECTION_CONGESTION = "CACHE_SECTION_CONGESTION";

	/**
	 * 实时事件缓存
	 * db-roaddiagramdataaccess
	 */
	String CACHE_REAL_TIME_EVENT = "CACHE_REAL_TIME_EVENT";
	String CACHE_REAL_TIME_EVENT_ZT = "CACHE_REAL_TIME_EVENT_ZT";
	/**
	 * 事态感知事件
	 * db-roaddiagramdataaccess
	 */
	String MONITOR_EVENT_UPDATE = "MONITOR_EVENT_UPDATE";

	/**
	 * 交通态势（路段）最新数据
	 * db-roaddiagramdataaccess
	 * 刘胜利
	 */
	String CACHE_TRAFFIC_SITUATION_LATEST = "CACHE_TRAFFIC_SITUATION_LATEST";


	/** 百度拥堵收费站*/
	String CACHE_TOLL_YD_BD = "CACHE_TOLL_YD_BD";
	/** 百度拥堵收费站-新 */
	String CACHE_TOLL_CONGESTION = "CACHE_TOLL_CONGESTION";

	String FLOW_CACHE = "FLOW_CACHE";

	/** 实得通行费路段排名*/
	String SECTION_FEE_REAL_RANK_CACHE = "SECTION_FEE_REAL_RANK_CACHE";

	/** 权限区分  实得通行费路段排名*/
	String CACHE_SECTION_YESTERDAY_OBTAIN_FEE_SECTION = "CACHE_SECTION_YESTERDAY_OBTAIN_FEE_SECTION";

	/** 智慧检测交通事件缓存*/
	String CACHE_TRAFFIC_EVENT = "CACHE_TRAFFIC_EVENT";

	/** 救援工单详情*/
	String CACHE_RESCUE_ORDER_DETAIL = "CACHE_RESCUE_ORDER_DETAIL";

	/** 事故救援统计（大屏） **/
	String CACHE_RESCUE_STATICS = "CACHE_RESCUE_STATICS";
	/**
	 * 行政区划
	 */
	String CACHE_DISTRICTS = "CACHE_DISTRICTS";

	/**
	 * 行政区划天气
	 */
	String CACHE_DISTRICTS_WEATHER = "CACHE_DISTRICTS_WEATHER";
	String CACHE_WARNING_WEATHER_CITY = "CACHE_WARNING_WEATHER_CITY_HF";
	String CACHE_WEATHER_PRE_WARN = "CACHE_WEATHER_PRE_WARN_HF";

	/**
	 * 称重车流
	 */
	String CACHE_WEIGH_FLOW = "CACHE_WEIGH_FLOW";

	/**
	 * 称重列表
	 */
	String CACHE_WEIGH_LIST = "CACHE_WEIGH_LIST";

	/**
	 * 查询类型
	 */
	String QUERY_TYPE_SECTION = "1";
	String QUERY_TYPE_TOLL = "2";
	String QUERY_TYPE_SERVICE = "3";

	/**
	 * 前台正序 -- 对应数值降序
	 * 前台倒序 -- 对应数值升序
	 */
	String POSITIVE_SEQUENCE = "desc";
	String NEGATIVE_SEQUENCE = "asc";

	/*
	 * 应急缓存
	 */
	/**
	 * 视频终端
 	 */
	String CACHE_SPDH = "CACHE_SPDH";
	String CACHE_DRONE = "CACHE_DRONE";

	/**
	 * 救援车辆
	 */
	String CACHE_CP = "CACHE_CP";

	/**
	 * 养护站
	 */
	String CACHE_YHZ = "CACHE_YHZ";

	/**
	 * 维护组
	 */
	String CACHE_WHZ = "CACHE_WHZ";

	/**
	 * 新大屏左侧缓存
	 */
	String CACHE_BRIEF_INTRODUCTION = "CACHE_BRIEF_INTRODUCTION";

	/**
	 * 临时停车——刘胜利
	 */
	String CACHE_TEMP_PARKING_WARNING = "CACHE_TEMP_PARKING_WARNING";

	/**
	 * 应急基地——刘胜利
	 */
	String CACHE_EMERGENCY_BASE = "CACHE_EMERGENCY_BASE";

	/**
	 * 服务区拥堵——刘胜利
	 */
	String CACHE_SERVICE_CONGESTION = "CACHE_SERVICE_CONGESTION";

	/**
	 * 服务区拥堵趋势分析——刘胜利
	 */
	String CACHE_SERVICE_CONGESTION_TREND = "CACHE_SERVICE_CONGESTION_TREND";

	/**
	 * 应急仓库——大脑管理平台
	 */
	String CACHE_EMERGENCY_WAREHOUSE = "CACHE_EMERGENCY_WAREHOUSE";
	/**
	 * 冰雪灾害预警——大脑管理平台
	 */
	String CACHE_ICE_WARNING = "CACHE_ICE_WARNING";

	String CACHE_EMERGENCY_STATION_INFO_NCBGLZX = "CACHE_EMERGENCY_STATION_INFO_NCBGLZX";
	String EMERGENCY_DISASTER_HIDDEN_DANGER_NCBGLZX = "EMERGENCY_DISASTER_HIDDEN_DANGER_NCBGLZX";

	/**
	 * 情报板
	 */
	String CACHE_EQUIPMENT_INTELLIGENCE = "CACHE_EQUIPMENT_INTELLIGENCE";

	/**
	 * 信息中台token cache
	 */
	String CACHE_DIGITAL_TOKEN = "CACHE_DIGITAL_TOKEN";

	String ACCESS_TOKEN = "access_token";

	String EXPIRES_IN = "expires_in";

	String ZERO = "0";
	String ONE = "1";
	String TWO = "2";
	String THREE = "3";
	String FOUR = "4";
	String FIVE = "5";
	String CODE = "code";
}
