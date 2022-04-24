package com.kingroad.brainui.config.sign;

import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.servlet.DispatcherType;

@Configuration
class FilterConfig {
/*    @Bean
    FilterRegistrationBean<ReusableRequestFilter> reusableRequestFilter() {
        FilterRegistrationBean<ReusableRequestFilter> frb = new FilterRegistrationBean<>();
        frb.setAsyncSupported(true);
        frb.setDispatcherTypes(DispatcherType.REQUEST);
        frb.setEnabled(true);
        frb.setFilter(new ReusableRequestFilter());
        frb.setName("reusableRequestFilter");
        frb.setOrder(1);
        frb.addUrlPatterns("/*");
        return frb;
    }*/
}
