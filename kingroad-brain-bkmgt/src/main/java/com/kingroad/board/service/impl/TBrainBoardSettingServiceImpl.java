package com.kingroad.board.service.impl;

import com.kingroad.board.domain.TBrainBoardSetting;
import com.kingroad.board.mapper.TBrainBoardSettingMapper;
import com.kingroad.board.service.TBrainBoardSettingService;
import com.kuiren.common.dao.JdbcTemplateDao;
import com.kuiren.common.mybatis.mapper.BaseMapper;
import com.kuiren.common.mybatis.service.MyBatisBaseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;

@Service("tBrainBoardSettingServiceImpl")
@Transactional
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

	@Override
	public String findPageId(String boardId) {
		return tBrainBoardSettingMapper.findPageId(boardId);
	}

	@Override
	public int add(TBrainBoardSetting tBrainBoardSetting) {
		String id = tBrainBoardSetting.getId();
		String groupId = tBrainBoardSetting.getGroupId();
		String boardId = tBrainBoardSetting.getBoardId();
		String pageId = tBrainBoardSetting.getPageId();
		String createUser = tBrainBoardSetting.getCreateUser();
		Date createTime = tBrainBoardSetting.getCreateTime();
		return tBrainBoardSettingMapper.add(id,groupId,boardId,pageId,createUser,createTime);
	}

	@Override
	public int deleteByPageId(String existPageId) {
		return tBrainBoardSettingMapper.deleteByPageId(existPageId);
	}

	@Override
	public int deleteItem(String boardId, String groupId) {
		return tBrainBoardSettingMapper.deleteItem(boardId,groupId);
	}
}
