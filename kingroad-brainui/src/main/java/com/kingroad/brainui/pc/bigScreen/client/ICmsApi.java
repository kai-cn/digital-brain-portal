package com.kingroad.brainui.pc.bigScreen.client;

import com.dtflys.forest.annotation.BaseRequest;
import com.dtflys.forest.annotation.Post;
import com.dtflys.forest.annotation.Query;

/**
 * 救援车辆坐标获取
 */
@BaseRequest(
        // 默认域名
        baseURL = "#{rescue.cms.url}",
        // 默认请求头
        headers = {
                "Accept: text/plain",
                "Connection: close"
        }
)
public interface ICmsApi {

    /**
     * 登录系统
     * @param account 账号
     * @param password 密码
     * @return jsonString
     */
    @Post(url = "/StandardApiAction_login.action", contentType = "text/plain", timeout = 8000)
    String login(@Query(value = "account") String account, @Query(value = "password")String password);

    /**
     * 登出
     * @param jsession      * @return
     * @return respond
     */
    @Post(url = "/StandardApiAction_logout.action", contentType = "text/plain", timeout = 8000)
    String logout(@Query(value = "jsession") String jsession);

    /**
     * 获取当前位置
     * "infos": [
     *         {
     *             "pos": "27.122450,114.903552",
     *             "wd": 27122450,
     *             "jd": 114903552,
     *             "tm": 1653617799000,
     *             "abbr": "",
     *             "vi": "赣D96536",
     *             "mlat": "27.118935",
     *             "mlng": "114.908340"
     *         }
     *     ]
     * @param jsession 登录后的令牌
     * @param vehiIdno 车牌 可以是多个，以','分割
     * @param toMap 地图经纬度转换 1表示经纬度转换为谷歌地图经纬度，2表示经纬度转换为百度地图经纬度
     * @return jsonString
     */
    @Post(url = "/StandardApiAction_vehicleStatus.action", contentType = "text/plain", timeout = 8000)
    String getNowLocation(@Query(value = "jsession") String jsession, @Query(value = "vehiIdno") String vehiIdno, @Query(value = "toMap")String toMap);

    /**
     * 获取车辆设备id
     * {
     *   "result": 0,
     *   "devices":[
     *     {
     *       "vid":"50000000000",
     *       "type":1,
     *       "did":"1234"
     *     },
     *     {
     *       "vid":"50000000000",
     *       "type":0,
     *       "did":"dsdasd21116"
     *     }
     *   ]
     * }
     * @param jsession 登录后的令牌
     * @param vehiIdno 车牌 可以是多个，以','分割
     * @return jsonString
     */
    @Post(url = "/StandardApiAction_getDeviceByVehicle.action", contentType = "text/plain", timeout = 8000)
    String getDevice(@Query(value = "jsession") String jsession, @Query(value = "vehiIdno") String vehiIdno);

    /**
     * 获取历史轨迹
     * @param jsession 登录后的令牌
     * @param devIdno 设备id
     * @param begintime 开始时间
     * @param endtime 结束时间
     * @param toMap 地图经纬度转换 1表示经纬度转换为谷歌地图经纬度，2表示经纬度转换为百度地图经纬度
     * @return jsonString
     */
    @Post(url = "/StandardApiAction_queryTrackDetail.action", contentType = "text/plain", timeout = 8000)
    String getHisLocation(@Query(value = "jsession") String jsession, @Query(value = "devIdno") String devIdno,
                          @Query(value = "begintime") String begintime, @Query(value = "endtime")String endtime, @Query(value = "toMap") int toMap);

}
