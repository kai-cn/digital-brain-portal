package com.kingroad.api;

import com.alibaba.fastjson.JSONObject;
import com.dtflys.forest.annotation.*;
import org.springframework.stereotype.Component;

import java.util.Map;

/**
 * 统一平台数据同步服务
 *
 * @author Alec
 * @create 2023-02-20 14:44
 */
@Component
@BaseRequest(
        // 默认域名
        baseURL = "#{data-sync.baseUrl}",
        headers = {
                "Connection: close"
        }
)
public interface IUnifiedPlatformApi {

        @Post(value = "#{data-sync.tokenUrl}/oauth/token?grant_type=client_credentials", contentType = "application/json", dataType = "json", timeout = 8000)
        JSONObject fetchToken(@Header Map<String,String> header);

        /**
         * 全量同步
         * @param header
         * @param body
         * @return
         */
        @Post(url = "/dataSync/fullBasicData", contentType = "application/x-www-form-urlencoded", dataType = "json", timeout = 8000)
        JSONObject fullBasicData(@Header Map<String,String> header, @Body Map<String,Object> body);

        /**
         * 增量同步
         * @param header
         * @param body
         * @return
         */
        @Post(url = "/dataSync/increBasicData", contentType = "application/x-www-form-urlencoded", dataType = "json", timeout = 8000)
        JSONObject increBasicData(@Header Map<String,String> header, @Body Map<String,Object> body);

        /**
         * 用户下发推送
         * @param header
         * @param body
         * @return
         */
        @Post(url = "/receiveData/userData", contentType = "application/x-www-form-urlencoded", timeout = 8000)
        JSONObject deliveryUserData(@Header Map<String,String> header, @Body("syncType") String syncType, @Body("data") String body);

}
