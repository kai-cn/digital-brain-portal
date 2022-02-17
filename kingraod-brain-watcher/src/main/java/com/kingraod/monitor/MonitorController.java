package com.kingraod.monitor;

/**
 * @Author: jiaokunpeng
 * @Date: 2022/1/18 14:40
 * @Description: com.kingraod.monitor
 * @version: 1.0
 */

import org.apache.http.HttpEntity;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClientBuilder;
import org.apache.http.util.EntityUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class MonitorController {

    // 健康状态码
    private static final String OK = "OK";
    private static final String ERROR = "ERROR";

    @Value("${brain.health-checkUrl}")
    String address;

    @GetMapping("getHealthCheck")
    public String getHealthCheck() {
        CloseableHttpClient httpClient = HttpClientBuilder.create().build();
        HttpGet httpGet = new HttpGet(address);
        try {
            HttpEntity responseEntity = httpClient.execute(httpGet).getEntity();
            return EntityUtils.toString(responseEntity);
        } catch (Exception e){
            return ERROR;
        }
    }

}