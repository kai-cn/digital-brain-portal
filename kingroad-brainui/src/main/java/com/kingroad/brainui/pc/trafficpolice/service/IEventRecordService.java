package com.kingroad.brainui.pc.trafficpolice.service;

import com.kingroad.brainui.pc.trafficpolice.domain.EventRecord;
import com.kuiren.common.mybatis.service.IMyBatisBaseService;

import java.util.List;

/**
 * IEventRecordService Description
 *
 * @author Alec
 * @date 2026-01-26 15:34
 */
public interface IEventRecordService extends IMyBatisBaseService<EventRecord,String> {

    /**
     * 保存事件
     * @param eventRecord  事件
     * @param type 1播报；2签收
     */
    void saveEvent(EventRecord eventRecord, String type);

    /**
     * 事件查询
     * @param userName 用户
     * @param eventIds 事件id
     * @return list
     */
    List<EventRecord> findEvents(String userName, List<String> eventIds);
}
