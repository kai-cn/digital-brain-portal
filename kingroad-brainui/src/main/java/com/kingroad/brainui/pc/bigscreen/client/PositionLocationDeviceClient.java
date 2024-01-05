package com.kingroad.brainui.pc.bigscreen.client;

import com.alibaba.fastjson.JSONObject;
import com.dtflys.forest.annotation.*;

/**
 * @author zzj
 * @ClassName PositionLocationDeviceClient
 * @Description
 * @Date 2023/8/24 10:37
 * @Version 1.0.0
 **/
@BaseRequest(
        // 默认域名
        baseURL = "#{positionLocationDevice.url}",
        // 默认请求头
        headers = {
                "Accept:application/json",
                "Connection:close",
                "nonceStr:#{sign.nonceStr}",
                "sign:${sign}"
        }
)
public interface PositionLocationDeviceClient {

        /**
         * 获取位置场景的设备数量统计数据接口调用
         *
         * @param tollCode 管理中心id
         * @return
         */
        @Get("/getPositionLocationDeviceNum")
        JSONObject getPositionLocationDeviceNum(@Query("tollCode") String tollCode);

        /**
         * 分页获取所有设备详情数据接口调用
         *
         * @param pageSize 分页大小
         * @param pageNum 页数
         * @param json
         * @return
         */
        @Post("/getDeviceDetail")
        JSONObject getDeviceDetail(@Query("pageSize") int pageSize, @Query("pageNum") int pageNum, @JSONBody JSONObject json);

        /**
         * 设备详情统计图数据接口调用
         *
         * @param json
         * @return
         */
        @Post("/getPieDiagramData")
        JSONObject getPieDiagramData(@JSONBody JSONObject json);

}
