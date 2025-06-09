package com.kingroad.brainui.pc.monitor.service.impl;

import com.kingroad.brainui.pc.monitor.domain.VideoTerminalRecords;
import com.kingroad.brainui.pc.monitor.mapper.VideoTerminalRecordsMapper;
import com.kingroad.brainui.pc.monitor.service.IVideoTerminalRecordsService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * VideoTerminalRecordsServiceImpl Description
 *
 * @author Alec
 * @date 2025-06-06 16:36
 */
@Service
public class VideoTerminalRecordsServiceImpl implements IVideoTerminalRecordsService {

    @Resource
    private VideoTerminalRecordsMapper videoTerminalRecordsMapper;

    @Override
    public int insertDataList(List<VideoTerminalRecords> list) {
        return videoTerminalRecordsMapper.insertDataList(list);
    }

    @Override
    public void deleteByProperty(String propertyName, String propertyValue) {
        videoTerminalRecordsMapper.deleteByCol(VideoTerminalRecords.Fields.tableName, propertyName, propertyValue);
    }

    @Override
    public List<VideoTerminalRecords> findByProperty(String propertyName, String propertyValue) {
        return videoTerminalRecordsMapper.findListByProp(VideoTerminalRecords.Fields.tableName, propertyName, propertyValue);
    }
}
