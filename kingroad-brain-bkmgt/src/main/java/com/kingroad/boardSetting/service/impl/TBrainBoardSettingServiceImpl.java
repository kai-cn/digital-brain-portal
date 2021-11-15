package com.kingroad.boardSetting.service.impl;

import com.kingroad.boardSetting.mapper.TBrainBoardSettingMapper;
import com.kuiren.common.dao.JdbcTemplateDao;
import com.kuiren.common.mybatis.mapper.BaseMapper;
import com.kuiren.common.mybatis.service.MyBatisBaseService;
import com.kingroad.boardSetting.domain.TBrainBoardSetting;
import com.kingroad.boardSetting.service.TBrainBoardSettingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

@Service("tBrainBoardSettingServiceImpl")
public class TBrainBoardSettingServiceImpl extends MyBatisBaseService<TBrainBoardSetting,String> implements TBrainBoardSettingService {
	public TBrainBoardSettingServiceImpl() {
		super();
		objClz = TBrainBoardSetting.class;
	}

	@Autowired
	TBrainBoardSettingMapper tBrainBoardSettingMapper;

	@Override
	public void setBaseMapper(@Qualifier("tBrainBoardSettingMapper") BaseMapper<TBrainBoardSetting> mapper) {
		super.setBaseMapper(mapper);
		this.baseMapper = mapper;
	}

	@Autowired
	@Override
	public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
		super.setJdbcTemplate(jdbcTemplate);
		jdbcDao = new JdbcTemplateDao<>(jdbcTemplate, TBrainBoardSetting.class);
	}

	@Override
	public TBrainBoardSetting findByBoardId(String boardId) {
		return tBrainBoardSettingMapper.findByBoardId(boardId);
	}
}
