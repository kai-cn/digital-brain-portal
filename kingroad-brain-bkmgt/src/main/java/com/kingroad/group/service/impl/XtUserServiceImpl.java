package com.kingroad.group.service.impl;

import com.kingroad.group.domain.OrgOrg;
import com.kingroad.group.mapper.TBrainGroupMapper;
import com.kingroad.group.mapper.XtUserMapper;
import com.kingroad.util.StringUtils;
import com.kuiren.common.dao.JdbcTemplateDao;
import com.kuiren.common.mybatis.mapper.BaseMapper;
import com.kuiren.common.mybatis.service.MyBatisBaseService;
import com.kingroad.group.domain.XtUser;
import com.kingroad.group.service.XtUserService;
import com.kuiren.common.page.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service("xtUserServiceImpl")
public class XtUserServiceImpl extends MyBatisBaseService<XtUser, String> implements XtUserService {
	static List<OrgOrg> orgList;

	@Autowired
	XtUserMapper xtUserMapper;

	@Autowired
	TBrainGroupMapper tBrainGroupMapper;

    public XtUserServiceImpl() {
        super();
        objClz = XtUser.class;
    }

    @Autowired
    @Override
    public void setBaseMapper(@Qualifier("xtUserMapper") BaseMapper<XtUser> mapper) {
        super.setBaseMapper(mapper);
        this.baseMapper = mapper;
    }

    @Autowired
    @Override
    public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
        super.setJdbcTemplate(jdbcTemplate);
        jdbcDao = new JdbcTemplateDao<>(jdbcTemplate, XtUser.class);
    }

	@Override
	public Page<XtUser> findPageLeft(Page<XtUser> page, String nowGroupId) {
		orgList = new ArrayList<>();
		if (page == null) {
			page = new Page();
		}
		String orgId = (String) page.getMeta().get("orgId");
		if (StringUtils.isNotEmpty(orgId)){
			getOrgList(orgId);
		}
		List<XtUser> list = xtUserMapper.findPageLeft(page, nowGroupId, orgList);
		page.setResult(list);
		int count = xtUserMapper.countByPageLeft(page, nowGroupId, orgList);
		page.setTotalCount(count);
		return page;
	}

	@Override
	public Page<XtUser> findPageRight(Page<XtUser> page, String nowGroupId) {
		orgList = new ArrayList<>();
		if (page == null) {
			page = new Page();
		}
		String orgId = (String) page.getMeta().get("orgId");
		if (StringUtils.isNotEmpty(orgId)){
			getOrgList(orgId);
		}
		List<XtUser> list = xtUserMapper.findPageRight(page, nowGroupId, orgList);
		page.setResult(list);
		int count = xtUserMapper.countByPageRight(page, nowGroupId, orgList);
		page.setTotalCount(count);
		return page;
	}

	private List<OrgOrg> getOrgList(String orgId) {
		List<OrgOrg> allOrg = tBrainGroupMapper.getAllOrg();
		OrgOrg org = new OrgOrg();
		org.setId(orgId);
		List<OrgOrg> parentList = new ArrayList<>();
		parentList.add(org);
		orgList.add(org);
		List<OrgOrg> list = setChildrenOrg(allOrg, parentList);
		return list;
	}

	private List<OrgOrg> setChildrenOrg(List<OrgOrg> allList, List<OrgOrg> parentList) {
		parentList.forEach(parent -> {
			List<OrgOrg> childrenList = new ArrayList<>();
			allList.forEach(all -> {
				if (parent.getId().equals(all.getParentId())) {
					childrenList.add(all);
					orgList.add(all);
				}
			});
			parent.setChildren(setChildrenOrg(allList, childrenList));
		});
		return parentList;
	}
}
