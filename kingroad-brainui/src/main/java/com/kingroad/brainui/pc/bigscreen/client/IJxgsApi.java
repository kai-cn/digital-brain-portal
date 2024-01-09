package com.kingroad.brainui.pc.bigscreen.client;

import com.alibaba.fastjson.JSONObject;
import com.dtflys.forest.annotation.BaseRequest;
import com.dtflys.forest.annotation.Header;
import com.dtflys.forest.annotation.JSONBody;
import com.dtflys.forest.annotation.Post;

/**
 * 救援车辆坐标获取
 */
@BaseRequest(
        // 默认域名
        baseURL = "#{rescue.jxgs.url}",
        // 默认请求头
        headers = {
                "Accept: */*",
                "Content-Type: application/json",
                "Connection: close"
        }
)
public interface IJxgsApi {

    /**
     * 登录系统
     * @param account 账号
     * @param password 密码
     * @return jsonString
     */
    @Post(url = "/video/webapi/user/login", timeout = 8000)
    JSONObject login(@JSONBody JSONObject json);

    /**
     * 获取历史轨迹
     * @param jsession 登录后的令牌
     * @param devIdno 设备id
     * @param begintime 开始时间
     * @param endtime 结束时间
     * @param toMap 地图经纬度转换 1表示经纬度转换为谷歌地图经纬度，2表示经纬度转换为百度地图经纬度
     * @return jsonString
     */
    @Post(url = "/video/webapi/location/get-trajectory-use-plate", timeout = 8000)
    JSONObject getHisLocation(@Header("Authorization") String accessToken, @JSONBody JSONObject json);

}
