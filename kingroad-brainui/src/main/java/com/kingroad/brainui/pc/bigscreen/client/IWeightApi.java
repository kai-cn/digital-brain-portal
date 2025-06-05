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
@BaseRequest(baseURL = "${weightUrl}", headers = {"Connection: close"}, contentType = "application/json")
public interface IWeightApi {


    @Get(url = "/query_border_weight_with_images", connectTimeout = 30000)
    JSONObject getBorderWeightWithImages(@Query("managercenter")String managerCenter, @Query("bordername")String borderName,
                                         @Query("checktime")String cherckTime, @Query("limit")Integer limit, @Query("offset")Integer offset);

}
