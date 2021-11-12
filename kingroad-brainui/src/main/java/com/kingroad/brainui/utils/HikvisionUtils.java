package com.kingroad.brainui.utils;/*
 * @ Author Michael Duan
 * @ Version 1.0.0
 * @ Date 2021/2/25
 */

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import com.hikvision.artemis.sdk.ArtemisHttpUtil;
import com.hikvision.artemis.sdk.config.ArtemisConfig;

import com.kingroad.brainui.web.video.entity.VideoPropertiesEntity;

public class HikvisionUtils {
	
	
	public static void initArtemisConfig(VideoPropertiesEntity entity) {
		if(ArtemisConfig.host == null) {
			ArtemisConfig.host = entity.getHost(); // artemis网关服务器ip端口
	        ArtemisConfig.appKey = entity.getAppKey();  // 秘钥appkey
	        ArtemisConfig.appSecret = entity.getSecret();// 秘钥appSecret
		}
	}
	
    /**
     * 获取海康视频信息
     * @param api       接口
     * @param body      参数
     * @param scheme	请求方式
     * @return
     * @throws IOException
     */
    @SuppressWarnings("serial")
	public static String getHikvisionData( String api,String body, String scheme) throws IOException {
        Map<String, String> path = new HashMap<String, String>(2) {
            {
                put(scheme, api);//根据现场环境部署确认是http还是https
            }
        };
        String contentType = "application/json";
        return ArtemisHttpUtil.doPostStringArtemis(path, body, null, null, contentType , null);
    }

}
