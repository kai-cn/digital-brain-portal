package com.kingroad.brainui.pc.bigscreen.client;

import com.alibaba.fastjson.JSONObject;
import com.dtflys.forest.annotation.*;

import java.util.Map;

/**
 * IHikvisionApi Description
 *
 * @author Alec
 * @date 2024-08-19 16:26
 */
@BaseRequest(baseURL = "${digitalUrl}", headers = {"Connection: close"}, contentType = "application/json")
public interface IWeightApi {

    @Post(value = "/oauth/token?client_id=${digitalUserId}&client_secret=${digitalPassword}")
    JSONObject getToken();

    @Get(url = "/service/api/data/query/ods_szdn_border_weight_with_images_addcode?client_id=${digitalUserId}", connectTimeout = 30000)
    JSONObject getBorderWeightWithImages(@Query("access_token")String access_token, @Query("location")String location,
                                         @Query("checkTime_start")String checkTime, @Query("checkTime_end")String checkTimeEnd,@Query("pageNumber")Integer pageNumber, @Query("pageSize")Integer pageSize);

}
