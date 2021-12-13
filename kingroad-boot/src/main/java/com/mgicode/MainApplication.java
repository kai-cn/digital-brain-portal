/**
 * Copyright 2016-2030 this code originate from mgicode framework, using it under the below License
 * <p>
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 * <p>
 * http://www.apache.org/licenses/LICENSE-2.0
 * <p>
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.mgicode;

import com.dtflys.forest.springboot.annotation.ForestScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.boot.autoconfigure.orm.jpa.HibernateJpaAutoConfiguration;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.ImportResource;
import org.springframework.scheduling.annotation.EnableScheduling;
import springfox.documentation.swagger2.annotations.EnableSwagger2;
import tk.mybatis.spring.annotation.MapperScan;


@SpringBootApplication(scanBasePackages = {"com.mgicode", "com.lanyuan", "com.kuiren", "com.kingroad"}, exclude = {DataSourceAutoConfiguration.class, HibernateJpaAutoConfiguration.class})
//@EnableWebMvc
@EnableSwagger2
@Configuration
@MapperScan(basePackages = {"com.mgicode.**.mapper", "com.lanyuan.*.mapper", "com.kingroad.*.mapper", "com.lanyuan.*.*.mapper", "com.kuiren.*.mapper"})
@ImportResource(locations = {"classpath*:/spring/config-spring*.xml", "classpath*:/META-INF/spring/mgicode-base-base.xml", "classpath*:/META-INF/spring/*.xml"})
@ForestScan("com.kingroad.brainui.**.client")
@EnableScheduling
public class MainApplication {

    public static void main(String[] args) {
        SpringApplication application = new SpringApplication(MainApplication.class);
        // application.setApplicationContextClass(XmlWebApplicationContext.class);
        application.run(args);
    }

}
