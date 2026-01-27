package com.kingroad.brainui.pc.trafficpolice.service.impl;

import com.kingroad.brainui.pc.trafficpolice.domain.EventRecord;
import com.kingroad.brainui.pc.trafficpolice.mapper.EventRecordMapper;
import com.kingroad.brainui.pc.trafficpolice.service.IEventRecordService;
import com.kuiren.auth.AuthContext;
import com.kuiren.auth.User;
import com.kuiren.common.dao.JdbcTemplateDao;
import com.kuiren.common.mybatis.mapper.BaseMapper;
import com.kuiren.common.mybatis.service.MyBatisBaseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;

/**
 * EventRecordServiceImpl Description
 *
 * @author Alec
 * @date 2026-01-26 15:34
 */
@Service
public class EventRecordServiceImpl extends MyBatisBaseService<EventRecord,String> implements IEventRecordService {

    String isPlay = "1";
    String isSign = "2";
    @Resource
    private EventRecordMapper eventRecordMapper;

    public EventRecordServiceImpl()
    {
        super();
        objClz = EventRecord.class;
    }

    @Autowired
    @Override
    public void setBaseMapper(@Qualifier("eventRecordMapper") BaseMapper<EventRecord> mapper) {
        super.setBaseMapper(mapper);
        this.baseMapper = mapper;
    }

    @Autowired
    @Override
    public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
        super.setJdbcTemplate(jdbcTemplate);
        jdbcDao = new JdbcTemplateDao<>(jdbcTemplate, EventRecord.class);
    }

    @Override
    public void saveEvent(EventRecord record, String type) {
        User user = AuthContext.getCurrentUser();
        String userName = user.getUserName();
        record.setUserName(userName);

        EventRecord query = new EventRecord();
        query.setEventId(record.getEventId());
        query.setUserName(userName);
        List<EventRecord> list = findList(query);
        if(!list.isEmpty()) {
            EventRecord eventRecord = list.get(0);
            if(isPlay.equals(type))
            {
                record.setId(eventRecord.getId());
                record.setIsSign(eventRecord.getIsSign());
                record.setIsPlay(1);
            }
            else if(isSign.equals(type))
            {
                record.setId(eventRecord.getId());
                record.setIsPlay(eventRecord.getIsPlay());
                record.setIsSign(1);
            }
            record.setUpdateBy(userName);
            record.setUpdateTime(new Date());
        }
        else
        {
            if(isPlay.equals(type))
            {
                record.setIsPlay(1);
                record.setIsSign(0);
            }
            else if(isSign.equals(type))
            {
                record.setIsPlay(0);
                record.setIsSign(1);
            }
            record.setCreateBy(userName);
            record.setCreateTime(new Date());
        }
        saveOrUpdate(record);
    }

    @Override
    public List<EventRecord> findEvents(String userName, List<String> eventIds) {
        return eventRecordMapper.findEvents(userName, eventIds);
    }
}
