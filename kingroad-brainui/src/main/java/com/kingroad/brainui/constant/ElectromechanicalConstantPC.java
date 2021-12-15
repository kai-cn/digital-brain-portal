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

	/**路段当日流量*/
	static final String SECTION_TODAY_FLOW_CACHE = "static final String";

	/**收费站基础信息*/
	static final String TOLL_CACHE = "TOLL_CACHE";

	/**收费站基础信息*/
	static final String CACHE_TOLLAGE_INFO = "CACHE_TOLLAGE_INFO";

	/**收费站当日客车货车流量信息*/
	static final String CACHE_TOLLAGE_DAY_FLOW = "CACHE_TOLLAGE_DAY_FLOW";

	/**收费站当日客车货车流量信息*/
	static final String CACHE_TOLLAGE_YD_TOATL = "CACHE_TOLLAGE_YD_TOATL";

	/**收费站当日客车货车流量信息*/
	static final String CACHE_TOLLAGE_CLOSE_TOTAL = "CACHE_TOLLAGE_CLOSE_TOTAL";
}
