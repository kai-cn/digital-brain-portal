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
package com.mgicode.configuration;

import com.kuiren.common.servlet.ResourceServlet;
import com.kuiren.common.util.AppconfigUtil;
import freemarker.cache.TemplateLookupStrategy;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

import javax.annotation.PostConstruct;

@Slf4j
@Configuration
@Data
@NoArgsConstructor
@AllArgsConstructor
public class FreeMarkerConfig {
    @Autowired
    private freemarker.template.Configuration configuration;

    @Value("${mgicode.theme:t1}")
    private String theme;

    @PostConstruct
    public void setConfigure() throws Exception {
      //  configuration.setTemplateLookupStrategy(TemplateLookupStrategy.);

        configuration.setSharedVariable("root", "");
        String themePath="themes/t1";
        configuration.setSharedVariable("themePath", themePath);
      //  configuration.setSharedVariable("adminThemePath", ResourceServlet.getAdminThemesPath());
       // configuration.setSharedVariable("adminThemePath", ResourceServlet.getFrontThemesPath());
        configuration.setSharedVariable("systemName", AppconfigUtil.val("mgicode.systemName"));
        configuration.setSharedVariable("_debug", AppconfigUtil.val("mgicode.debug"));
    }

}

