package com.kingroad.brainui.config.sign;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class SignConfig implements WebMvcConfigurer {

	@Autowired
	private SignInterceptor signInterceptor;

	@Override
	public void addInterceptors(InterceptorRegistry registry) {
		registry.addInterceptor(signInterceptor).addPathPatterns("/**").excludePathPatterns("/doc.html",
				"/swagger**/**", "/v2/**", "/**/*.js", "/**/*.css", "/image/**", "/img/**","/sso/**");
	}

}
