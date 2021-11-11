package com.kingroad.brainui.config.sign;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import lombok.Data;

@Data
@Configuration
@ConfigurationProperties("sign")
public class SignProperty {

	// 是否开启验签
	private boolean active;
	// 盐
	private String salt;
	
}
