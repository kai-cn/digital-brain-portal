package com.kingroad.brainui.pc.bigScreen.client;

import com.dtflys.forest.annotation.Body;
import com.dtflys.forest.annotation.Headers;
import com.dtflys.forest.annotation.Post;

import java.util.Map;

/**
 * IMaintainCloudApi
 * 养护三方接口
 *
 * @author 59986
 * @date 2022-06-27 15:54
 */
public interface IMaintainCloudApi {

    /**
     * 获取隧道详情url
     * @param body 参数json
     * @return 响应json
     */
    @Headers({ "Connection:close"})
    @Post(url = "#{maintain.tunnelPopUrl}", contentType = "application/json", dataType = "json", timeout = 30000)
    Map<String, Object> getTunnelPopUrl(@Body String body);

}
