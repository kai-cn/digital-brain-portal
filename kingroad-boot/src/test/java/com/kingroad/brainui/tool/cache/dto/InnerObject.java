package com.kingroad.brainui.tool.cache.dto;

import com.kingroad.brainui.tool.cache.anno.RedisCacheField;

import lombok.Data;

@Data
public class InnerObject {
	
	@RedisCacheField("sectionName")
	private String sectionName;

	@RedisCacheField("code")
	private String code;
	
	private String orgName;
	
	private String orgCode;
	
	private String name;
	
}