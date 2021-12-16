package com.kingroad.brainui.tool.cache;

import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import com.kingroad.brainui.constant.ElectromechanicalConstant;
import com.kingroad.brainui.tool.cache.dto.CacheTestDto;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
import com.mgicode.MainApplication;

@RunWith(SpringRunner.class)
//获取启动类，加载配置，确定装载 Spring 程序的装载方法，它回去寻找 主配置启动类（被 @SpringBootApplication 注解的）
@SpringBootTest(classes = MainApplication.class)
public class RedisCacheConverterTest {

    @Test
    void cacheTest() {
    	try {
    		CacheTestDto cache = RedisCacheConvertUtils.getCache(ElectromechanicalConstant.FLOW_TYPE_TOLL_CACHE_KEY_NAME, CacheTestDto.class);
    		System.out.println(cache);
		} catch (Exception e) {
			e.printStackTrace();
		}
    	
    }
	
}
