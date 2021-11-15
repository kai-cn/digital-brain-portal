package com.kingroad.group.service.impl;

import com.kingroad.group.domain.OrgOrg;
import com.kingroad.group.domain.OrgUserVO;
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

import java.util.ArrayList;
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
	public List<OrgUserVO> getUserNotInGroup() {
		/*获取组织机构树*/
		List<OrgUserVO> allOrg = getAllOrg();
		/*获取未分配群组的人员列表*/
		List<OrgUserVO> allUser = tBrainGroupMapper.getUserNotInGroup();
		/*设置返回结果集*/
		List<OrgUserVO> list = new ArrayList<>();

		OrgUserVO orgIn = new OrgUserVO();
		orgIn.setName("内部人员");
		orgIn.setChildren(setUserToOrg(allOrg, allUser, "0"));

		OrgUserVO orgOut = new OrgUserVO();
		orgOut.setName("外部人员");
		orgOut.setChildren(setUserToOrg(allOrg, allUser, "1"));

		list.add(orgIn);
		list.add(orgOut);
		return list;
	}

	@Override
	public List<OrgUserVO> getUserByGroupId(String id) {
		/*获取组织机构树*/
		List<OrgUserVO> allOrg = getAllOrg();
		/*根据群组ID获取人员*/
		List<OrgUserVO> allUser = tBrainGroupMapper.getUserByGroupId(id);
		/*设置返回结果集*/
		List<OrgUserVO> list = new ArrayList<>();

		OrgUserVO orgIn = new OrgUserVO();
		orgIn.setName("内部人员");
		orgIn.setChildren(setUserToOrg(allOrg, allUser, "0"));

		OrgUserVO orgOut = new OrgUserVO();
		orgOut.setName("外部人员");
		orgOut.setChildren(setUserToOrg(allOrg, allUser, "1"));

		list.add(orgIn);
		list.add(orgOut);
		return list;
	}

	public List<OrgUserVO> setUserToOrg(List<OrgUserVO> allOrg, List<OrgUserVO> allUser, String isOutUser){
		allOrg.forEach(org -> {
			if (org.getChildren().size()>0){
				setUserToOrg(org.getChildren(), allUser, isOutUser);
			}else {
				List<OrgUserVO> list = new ArrayList<>();
				allUser.forEach(user -> {
					if (org.getId().equals(user.getParentId()) && isOutUser.equals(user.getIsOutUser())){
						list.add(user);
					}
				});
				org.setChildren(list);
			}
		});
		return allOrg;
	}

	private List<OrgUserVO> getAllOrg(){
		List<OrgUserVO> allOrg = tBrainGroupMapper.getAllOrg();
		List<OrgUserVO> parentOrg = getParentOrg(allOrg);
		List<OrgUserVO> childrenOrg = getChildrenOrg(allOrg, parentOrg);
		return childrenOrg;
	}

	private List<OrgUserVO> getParentOrg(List<OrgUserVO> allOrg){
		List<OrgUserVO> parentOrg = new ArrayList<>();
		allOrg.forEach(org -> {
			if("".equals(org.getParentId())){
				parentOrg.add(org);
			}
		});
		return parentOrg;
	}

	private List<OrgUserVO> getChildrenOrg(List<OrgUserVO> allList,List<OrgUserVO> parentList){
		parentList.forEach(parent -> {
			List<OrgUserVO> childrenList = new ArrayList<>();
			allList.forEach(all -> {
				if(parent.getId().equals(all.getParentId())){
					childrenList.add(all);
				}
			});
			parent.setChildren(getChildrenOrg(allList,childrenList));
		});
		return parentList;
	}
}
