package com.kingroad.brainui.pc.monitor.service;

import com.kingroad.brainui.pc.monitor.domain.VideoTerminalRecords;

import java.util.List;

/**
 * IVideoTerminalRecordsService Description
 *
 * @author Alec
 * @date 2025-06-06 16:32
 */
public interface IVideoTerminalRecordsService {

    /**
     * 批量插入数据
     * @param list List
     * @return int
     */
    int insertDataList(List<VideoTerminalRecords> list);

    /**
     * 根据属性删除数据
     * @param propertyName 属性名
     * @param propertyValue 属性值
     */
    void deleteByProperty(String propertyName, String propertyValue);

    /**
     * 根据属性查询数据
     * @param propertyName 属性名
     * @param propertyValue 属性值
     * @return List
     */
    List<VideoTerminalRecords> findByProperty(String propertyName, String propertyValue);
}
