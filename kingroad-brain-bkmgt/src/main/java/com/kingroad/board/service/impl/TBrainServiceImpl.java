package com.kingroad.board.service.impl;

import com.kuiren.common.dao.JdbcTemplateDao;
import com.kuiren.common.mybatis.mapper.BaseMapper;
import com.kuiren.common.mybatis.service.MyBatisBaseService;
import com.kingroad.board.domain.TBrain;
import com.kingroad.board.service.TBrainService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

@Service("tBrainServiceImpl")
public class TBrainServiceImpl extends MyBatisBaseService<TBrain,String> implements TBrainService {
	public TBrainServiceImpl() {
		super();
		objClz = TBrain.class;
	}

	@Autowired
	@Override
	public void setBaseMapper(@Qualifier("tBrainMapper") BaseMapper<TBrain> mapper) {
		super.setBaseMapper(mapper);
		this.baseMapper = mapper;
	}

	@Autowired
	@Override
	public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
		super.setJdbcTemplate(jdbcTemplate);
		jdbcDao = new JdbcTemplateDao<>(jdbcTemplate, TBrain.class);
	}
}
