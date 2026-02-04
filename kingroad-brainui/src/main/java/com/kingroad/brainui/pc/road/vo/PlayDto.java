package com.kingroad.brainui.pc.road.vo;

import lombok.Data;

/**
 * PlayDto Description
 *
 * @author Alec
 * @date 2026-01-31 09:37
 */
@Data
public class PlayDto {

    /**
     * 设备ID
     */
    private String id;

    /**
     * 播放内容
     */
    private String content;

    /**
     * 媒体形式1是文字,2媒体,3本地录音文件
     */
    private String audioType;

    /**
     * 音量(0-100)
     */
    private Integer volume;

    /**
     * 播放方式 1时长 2次数
     */
    private String playType;

    /**
     * 播放时长
     */
    private Integer playTime;

    /**
     * 播放次数
     */
    private Integer playCount;

    /**
     * 音频ID
     */
    private String audioId;

    /**
     * 音频名称
     */
    private String audioName;

}
