package com.kingroad;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.boot.autoconfigure.orm.jpa.HibernateJpaAutoConfiguration;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.ImportResource;

import com.dtflys.forest.springboot.annotation.ForestScan;

import springfox.documentation.swagger2.annotations.EnableSwagger2;
import tk.mybatis.spring.annotation.MapperScan;


/**
 * 项目通用启动类
 * 
 * @type BaseProjectApp
 * @author Qiuchen
 * @date 2021年3月24日
 * 
 */
@SpringBootApplication(scanBasePackages = {"com.mgicode", "com.lanyuan", "com.kuiren","com.kingroad"}, exclude = {DataSourceAutoConfiguration.class, HibernateJpaAutoConfiguration.class})
@EnableSwagger2
@Configuration
@MapperScan(basePackages = {"com.mgicode.**.mapper", "com.lanyuan.*.mapper", "com.kingroad.*.mapper", "com.lanyuan.*.*.mapper", "com.kuiren.*.mapper"})
@ImportResource(locations = {"classpath*:/spring/config-spring*.xml", "classpath*:/META-INF/spring/mgicode-base-base.xml", "classpath*:/META-INF/spring/*.xml"})
@ForestScan("com.kingroad.brainui.**.client")
public class BrainUIServer {
	public static void main(String[] args) {
		SpringApplication.run(BrainUIServer.class, args);
	}
}