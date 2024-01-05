package com.kingroad.brainui.pc.cacheentity.servicearea;

import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 服务区日流量信息详情
 * @author DY-Qiuchen
 *
 */
@Data
@ApiModel("服务区日流量信息详情")
public class ServiceAreaDayFlowInfo {

	/**
	 * 日期信息
	 */
	@ApiModelProperty("日期信息")
	@RedisCacheField(value = "day")
	private String day;

	/**
	 * 对应日期的客车流量信息
	 */
	@ApiModelProperty("对应日期的流量信息")
	@RedisCacheField(value = "flow")
	private BigDecimal flow;
}
