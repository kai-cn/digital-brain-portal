package com.kingroad.brainui.pc.bigscreen.client;

import com.alibaba.fastjson.JSONObject;
import com.dtflys.forest.annotation.*;

/**
 * IHikvisionApi Description
 *
 * @author Alec
 * @date 2024-08-19 16:26
 */
@BaseRequest(baseURL = "${digitalUrl}", headers = {"Connection: close"}, contentType = "application/json")
public interface IDigitalApi {

    /**
     * 获取token
     * @return token
     */
    @Post(value = "/oauth/token?client_id=${digitalUserId}&client_secret=${digitalPassword}")
    JSONObject getToken();

    /**
     * 获取桥梁称重数据
     * @param accessToken 获取的token
     * @param location 位置名称
     * @param checkTime 查询开始时间
     * @param checkTimeEnd 查询结束时间
     * @param pageNumber 页码
     * @param pageSize 每页数量
     * @return 桥梁称重数据
     */
    @Get(url = "/service/api/data/query/ods_szdn_border_weight_with_images_addcode?client_id=${digitalUserId}", connectTimeout = 30000)
    JSONObject getBorderWeightWithImages(@Query("access_token")String accessToken, @Query("location")String location,
                                         @Query("checkTime_start")String checkTime, @Query("checkTime_end")String checkTimeEnd,@Query("pageNumber")Integer pageNumber, @Query("pageSize")Integer pageSize);

}
