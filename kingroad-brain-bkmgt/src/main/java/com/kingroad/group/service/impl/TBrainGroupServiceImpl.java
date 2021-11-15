package com.kingroad.group.service.impl;

import com.kingroad.group.domain.XtUser;
import com.kingroad.group.mapper.TBrainGroupMapper;
import com.kuiren.common.dao.JdbcTemplateDao;
import com.kuiren.common.mybatis.mapper.BaseMapper;
import com.kuiren.common.mybatis.service.MyBatisBaseService;
import com.kingroad.group.domain.TBrainGroup;
import com.kingroad.group.service.TBrainGroupService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service("tBrainGroupServiceImpl")
public class TBrainGroupServiceImpl extends MyBatisBaseService<TBrainGroup,String> implements TBrainGroupService {
	@Autowired
	TBrainGroupMapper tBrainGroupMapper;

	public TBrainGroupServiceImpl() {
		super();
		objClz = TBrainGroup.class;
	}

	@Autowired
	@Override
	public void setBaseMapper(@Qualifier("tBrainGroupMapper") BaseMapper<TBrainGroup> mapper) {
		super.setBaseMapper(mapper);
		this.baseMapper = mapper;
	}

	@Autowired
	@Override
	public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
		super.setJdbcTemplate(jdbcTemplate);
		jdbcDao = new JdbcTemplateDao<>(jdbcTemplate, TBrainGroup.class);
	}

	@Override
	public int setDefaultGroup(String id) {
		tBrainGroupMapper.resetDefaultGroup();
		return tBrainGroupMapper.setDefaultGroup(id);
	}

	@Override
	public List<XtUser> getUserNotInGroup(XtUser xtUser) {
		return tBrainGroupMapper.getUserNotInGroup(xtUser);
	}

	@Override
	public List<XtUser> getUserByGroupId(String id, XtUser xtUser) {
		return tBrainGroupMapper.getUserByGroupId(id, xtUser);
	}
}
