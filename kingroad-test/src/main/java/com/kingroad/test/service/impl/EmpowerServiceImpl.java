package com.kingroad.test.service.impl;

import com.kingroad.test.domain.Empower;
import com.kingroad.test.service.EmpowerService;
import com.kuiren.common.dao.JdbcTemplateDao;
import com.kuiren.common.mybatis.mapper.BaseMapper;
import com.kuiren.common.mybatis.service.MyBatisBaseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

@Service("empowerServiceImpl")
public class EmpowerServiceImpl extends MyBatisBaseService<Empower,String> implements EmpowerService {
	public EmpowerServiceImpl() {
		super();
		objClz = Empower.class;
	}

	@Autowired
	@Override
	public void setBaseMapper(@Qualifier("empowerMapper") BaseMapper<Empower> mapper) {
		super.setBaseMapper(mapper);
		this.baseMapper = mapper;
	}

	@Autowired
	@Override
	public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
		super.setJdbcTemplate(jdbcTemplate);
		jdbcDao = new JdbcTemplateDao<>(jdbcTemplate, Empower.class);
	}
}
