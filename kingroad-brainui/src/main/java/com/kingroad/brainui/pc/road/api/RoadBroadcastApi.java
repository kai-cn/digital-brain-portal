package com.kingroad.brainui.pc.road.api;

import com.alibaba.fastjson.JSONObject;
import com.dtflys.forest.annotation.*;
import com.kingroad.brainui.pc.road.vo.PlayDto;

import java.io.File;
import java.util.Map;

/**
 * RoadBroadcastApi Description
 *
 * @author Alec
 * @date 2026-01-29 17:14
 */
@BaseRequest(baseURL = "${roadBroadcast}", headers = {"Connection: close"}, connectTimeout = 300000, readTimeout = 300000)
public interface RoadBroadcastApi {

    /**
     * sendRoadBroadcastMap Description
     * 上传语音文件或文字
     * @param headers {"clientId": "", "timestamp": "", "nonce":"", "sign":""}；
     *                sign(签名方式): md5 uppercase
     * @param file 语音文件
     * @param text 文字
     * @return json
     */
    @Post(url = "/uploadDriverInfo", contentType = "multipart/form-data")
    JSONObject sendRoadBroadcastMap(@Header Map<String, Object> headers, @DataFile("photo1") File file, @Body("enterpriseName") String text);

    /**
     * 停止广播
     * @param headers m
     * @param id id
     * @return json
     */
    @Post(url = "/api/v1/broadcast/stop")
    JSONObject stopBroadcast(@Header Map<String, Object> headers, @JSONBody("id")String id);

    /**
     * 播放广播
     * @param headers m
     * @param file f
     * @param json {"id":"", "content":"", "audioType":"", "volume": 15, "playType":"", "playTime":1, "playCount":1, "audioId":"", "audioName":""}
     * @return json
     */
    @Post(url = "/api/v1/broadcast/play", contentType = "multipart/form-data")
    JSONObject playBroadcast(@Header Map<String, Object> headers, @DataFile("file")File file, @Body(value = "request", partContentType = "application/json") String json);

    /**
     * 当前状态
     * @param headers m
     * @param id id
     * @return json
     */
    @Post(url = "/api/v1/broadcast/currentState")
    JSONObject currentState(@Header Map<String, Object> headers, @JSONBody("id")String id);

    /**
     * 当前播放内容
     * @param headers m
     * @param id id
     * @return json
     */
    @Post(url = "/api/v1/broadcast/currentPlayContext")
    JSONObject currentPlayContext(@Header Map<String, Object> headers, @JSONBody("id")String id);

    /**
     * 音频列表
      * @param headers m
      * @param id id
      * @return json
     */
    @Post(url = "/api/v1/broadcast/audioList")
    JSONObject audioList(@Header Map<String, Object> headers, @JSONBody("id")String id);
}
