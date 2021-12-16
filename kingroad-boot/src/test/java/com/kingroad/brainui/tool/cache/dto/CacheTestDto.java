package com.kingroad.brainui.tool.cache.dto;

import java.util.List;

import com.kingroad.brainui.constant.ElectromechanicalConstant;
import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;

import lombok.Data;

@Data
@RedisCacheData(ElectromechanicalConstant.CACHE_FLOW_RANK)
public class CacheTestDto {
	
	@RedisCacheField(value = "in", type = RedisCacheFieldTypeEnum.LIST)
	private List<InnerObject> in;

	@RedisCacheField(value = "out", type = RedisCacheFieldTypeEnum.LIST)
	private List<InnerObject> out;



}
