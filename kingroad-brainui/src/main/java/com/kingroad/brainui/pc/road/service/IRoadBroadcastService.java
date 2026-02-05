package com.kingroad.brainui.pc.road.service;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.pc.road.domain.RoadBroadcast;
import com.kingroad.brainui.pc.road.vo.PlayDto;
import com.kuiren.common.mybatis.service.IMyBatisBaseService;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.util.List;

/**
 * IRoadBroadcastService Description
 *
 * @author Alec
 * @date 2026-01-29 14:07
 */
public interface IRoadBroadcastService extends IMyBatisBaseService<RoadBroadcast,String> {

    /**
     * findListWithState Description
     * 查询列表
     * @param query 查询参数
     * @return json
     */
    List<RoadBroadcast> findListWithState(RoadBroadcast query);

    /**
     * findByIdWithState Description
     * 根据id查询
     * @param id id
     * @return json
     */
    RoadBroadcast findByIdWithState(String id);

    /**
     * sendBroadcast Description
     * 发送广播
     * @param voiceFile 语音文件
     * @param text 文字
     * @return json
     */
    String sendBroadcast(MultipartFile voiceFile, String text);

    /**
     * 停止广播
     * @param id id
     * @return json
     */
    JSONObject stopBroadcast(String id);

    /**
     * 获取当前状态
     * @param id id
     * @return json
     */
    JSONObject currentState(String id);

    /**
     * 获取当前播放内容
     * @param id id
     * @return json
     */
    JSONObject currentPlayContext(String id);

    /**
     * 获取音频列表
     * @param id id
     * @return json
     */
    JSONObject audioList(String id);

    /**
     * 播放广播
     * @param file 文件
     * @param dto 参数
     * @return json
     */
    JSONObject playBroadcast(File file, PlayDto dto);

    /**
     * 复制数据
     */
    void copyFromCopy();

    /**
     * 获取交警广播列表
     * @param sectionJson 路段
     * @return json
     */
    JSONArray findListForPolice(JSONObject sectionJson);

}
