package com.kingroad.brainui.pc.cacheEntity.servicearea;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;
import java.util.Map;

/**
 * 服务区车流量信息
 * @author DY-Qiuchen
 *
 */
@Data
@ApiModel("服务区车流量信息")
@RedisCacheData(value = "SERVICE_AREA_FLOW")
public class ServiceAreaFlowInfo {

	/**
	 * 服务区编码
	 */
	@ApiModelProperty("服务区编码")
	@RedisCacheField(value = "serviceCode")
	private String serviceCode;
	
	/**
	 * 服务区名称
	 */
	@ApiModelProperty("服务区名称")
	@RedisCacheField(value = "serviceName")
	private String serviceName;

	/**
	 * 服务日客车流量数组
	 */
	@ApiModelProperty("服务日客车流量数组")
	@RedisCacheField(value = "dayCarFlowList", type = RedisCacheFieldTypeEnum.LIST)
	private List<ServiceAreaDayFlowInfo> dayCarFlowList;

	/**
	 * 服务日货车流量数组
	 */
	@ApiModelProperty("服务日货车流量数组")
	@RedisCacheField(value = "dayTruckFlowList", type = RedisCacheFieldTypeEnum.LIST)
	private List<ServiceAreaDayFlowInfo> dayTruckFlowList;

	//服务日流量详情
//	private Map<String, List<ServiceAreaDayFlowInfo>> dayFlowDetailList;
}
