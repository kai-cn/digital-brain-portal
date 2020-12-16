package com.kingroad.brainui.tool.cache.dto;

import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import lombok.Data;

/**
 * @Author: jiaokunpeng
 * @Date: 2021/12/16 14:30
 * @Description: com.kingroad.brainui.web.brief.controller
 * @version: 1.0
 */
@Data
public class Day {
	
	@RedisCacheField("abnormal_rate")
	private String today_flow;

	@RedisCacheField("abnormal_rate")
	private String abnormal_rate;
}
