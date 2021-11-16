package com.kingroad.groupType.service.impl;

import com.kuiren.common.dao.JdbcTemplateDao;
import com.kuiren.common.mybatis.mapper.BaseMapper;
import com.kuiren.common.mybatis.service.MyBatisBaseService;
import com.kingroad.groupType.domain.TBrainGroupType;
import com.kingroad.groupType.service.TBrainGroupTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service("tBrainGroupTypeServiceImpl")
@Transactional
public class TBrainGroupTypeServiceImpl extends MyBatisBaseService<TBrainGroupType,String> implements TBrainGroupTypeService {
	public TBrainGroupTypeServiceImpl() {
		super();
		objClz = TBrainGroupType.class;
	}

	@Autowired
	@Override
	public void setBaseMapper(@Qualifier("tBrainGroupTypeMapper") BaseMapper<TBrainGroupType> mapper) {
		super.setBaseMapper(mapper);
		this.baseMapper = mapper;
	}

	@Autowired
	@Override
	public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
		super.setJdbcTemplate(jdbcTemplate);
		jdbcDao = new JdbcTemplateDao<>(jdbcTemplate, TBrainGroupType.class);
	}
}
