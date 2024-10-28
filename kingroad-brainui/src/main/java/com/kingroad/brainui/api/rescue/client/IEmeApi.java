package com.kingroad.brainui.api.rescue.client;

import com.alibaba.fastjson.JSONObject;
import com.dtflys.forest.annotation.BaseRequest;
import com.dtflys.forest.annotation.Get;
import com.dtflys.forest.annotation.Header;

/**
 * IEmeApi Description
 *
 * @author Alec
 * @date 2024-10-28 11:06
 */
@BaseRequest(
        baseURL = "http://36.200.20.19:8092",
        headers = {
                "Content-Type: application/json; charset=UTF-8",
                "Connection: close"
        }
)
public interface IEmeApi {

    /**
     * 获取应急单兵、电话树形结构
     * @param token token
     * @return json
     */
    @Get("/moudles/tGroupInfo/treeList")
    JSONObject getTerTreeList(@Header("authorization") String token);

}
