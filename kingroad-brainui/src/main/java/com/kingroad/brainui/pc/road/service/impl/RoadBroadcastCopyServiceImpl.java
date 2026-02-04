package com.kingroad.brainui.pc.road.service.impl;

import com.kingroad.brainui.pc.road.api.RoadBroadcastApi;
import com.kingroad.brainui.pc.road.domain.RoadBroadcastCopy;
import com.kingroad.brainui.pc.road.mapper.RoadBroadcastCopyMapper;
import com.kingroad.brainui.pc.road.service.IRoadBroadcastCopyService;
import com.kuiren.common.dao.JdbcTemplateDao;
import com.kuiren.common.mybatis.mapper.BaseMapper;
import com.kuiren.common.mybatis.service.MyBatisBaseService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * 道路广播基础表(RoadBroadcast)表服务实现类
 *
 * @author makejava
 * @since 2026-01-29 14:10:14
 */
@Slf4j
@Service
public class RoadBroadcastCopyServiceImpl extends MyBatisBaseService<RoadBroadcastCopy, String> implements IRoadBroadcastCopyService {

    @Resource
    private RoadBroadcastCopyMapper roadBroadcastCopyMapper;

    @Resource
    private RoadBroadcastApi roadBroadcastApi;

    public RoadBroadcastCopyServiceImpl() {
        super();
        objClz = RoadBroadcastCopy.class;
    }

    @Autowired
    @Override
    public void setBaseMapper(@Qualifier("roadBroadcastCopyMapper") BaseMapper<RoadBroadcastCopy> mapper) {
        super.setBaseMapper(mapper);
        this.baseMapper = mapper;
    }

    @Autowired
    @Override
    public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
        super.setJdbcTemplate(jdbcTemplate);
        jdbcDao = new JdbcTemplateDao<>(jdbcTemplate, RoadBroadcastCopy.class);
    }
}
