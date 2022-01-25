package com.kingroad.brainui.pc.cacheEntity.servicearea;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 服务区流量排名详情
 * @author DY-Qiuchen
 *
 */
@Data
@ApiModel("服务区车昨日流量信息")
@RedisCacheData(value = "CACHE_SERVICE_YESTERDAY_CAR_FLOW_RANK_COPY")
public class ServiceAreaFlowRankDetail {

	/**
	 * 服务区编码
	 */
	@ApiModelProperty("服务区编码")
	@RedisCacheField(value = "serviceCode")
	private String serviceCode;

	/**
	 * 服务区排名
	 */
	@ApiModelProperty("服务区排名")
	@RedisCacheField(value = "rank")
	private Integer rank;

	/**
	 * 服务区流量
	 */
	@ApiModelProperty("服务区流量")
	@RedisCacheField(value = "flow")
	private Integer flow;
}
