package com.kingroad.group.service.impl;

import com.kingroad.group.domain.*;
import com.kingroad.group.mapper.TBrainGroupMapper;
import com.kuiren.common.dao.JdbcTemplateDao;
import com.kuiren.common.mybatis.mapper.BaseMapper;
import com.kuiren.common.mybatis.service.MyBatisBaseService;
import com.kingroad.group.service.TBrainGroupService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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
	@Transactional
	public int setDefaultGroup(String id) {
		tBrainGroupMapper.resetDefaultGroup();
		return tBrainGroupMapper.setDefaultGroup(id);
	}

	@Override
	public List<OrgUserVO> getUserNotInGroup(String id) {
		/*获取组织机构树内部*/
		List<OrgUserVO> inOrg = getAllOrg("1");
		/*获取组织机构树外部*/
		List<OrgUserVO> outOrg = getAllOrg("2");
		/*获取未分配群组的人员列表*/
		List<OrgUserVO> allUser = tBrainGroupMapper.getUserNotInGroup(id);
		List<TBrainUserGroup> allUserGroup = tBrainGroupMapper.getAllUserGroup();
        allUser.forEach(user -> {
			String parentId = user.getIsOutUser().equals("1")?"wb2"+user.getParentId():"nb1"+user.getParentId();
			user.setParentId(parentId);
            allUserGroup.forEach(tBrainUserGroup -> {
                if (user.getId().equals(tBrainUserGroup.getUserId())){
                    String name = user.getName();
                    user.setName(name+"（"+tBrainUserGroup.getGroupName()+"）");
                }
            });
        });
		/*设置返回结果集*/
		List<OrgUserVO> list = new ArrayList<>();

		OrgUserVO orgIn = new OrgUserVO();
		orgIn.setName("内部人员");
		orgIn.setId("1nb");
		orgIn.setParentId("0");
		orgIn.setChildren(setUserToOrg(inOrg, allUser, "0"));

		OrgUserVO orgOut = new OrgUserVO();
		orgOut.setName("外部人员");
		orgOut.setId("2wb");
		orgOut.setParentId("0");
		orgOut.setChildren(setUserToOrg(outOrg, allUser, "1"));

		list.add(orgIn);
		list.add(orgOut);
		return list;
	}

	@Override
	public List<OrgUserVO> getUserByGroupId(String id) {
		/*获取组织机构树内部*/
		List<OrgUserVO> inOrg = getAllOrg("1");
		/*获取组织机构树外部*/
		List<OrgUserVO> outOrg = getAllOrg("2");
		/*根据群组ID获取人员*/
		List<OrgUserVO> allUser = tBrainGroupMapper.getUserByGroupId(id);
		allUser.forEach(user -> {
			String parentId = user.getIsOutUser().equals("1")?"wb2"+user.getParentId():"nb1"+user.getParentId();
			user.setParentId(parentId);
		});
		/*设置返回结果集*/
		List<OrgUserVO> list = new ArrayList<>();

		OrgUserVO orgIn = new OrgUserVO();
		orgIn.setName("内部人员");
		orgIn.setId("1nb");
		orgIn.setParentId("0");
		orgIn.setChildren(setUserToOrg(inOrg, allUser, "0"));

		OrgUserVO orgOut = new OrgUserVO();
		orgOut.setName("外部人员");
		orgOut.setId("2wb");
		orgOut.setParentId("0");
		orgOut.setChildren(setUserToOrg(outOrg, allUser, "1"));

		list.add(orgIn);
		list.add(orgOut);
		return list;
	}


	public List<OrgUserVO> setUserToOrg(List<OrgUserVO> allOrg, List<OrgUserVO> allUser, String isOutUser){
        allOrg.forEach(org -> {
			List<OrgUserVO> children = org.getChildren();
			allUser.forEach(user -> {
				if (org.getId().equals(user.getParentId()) && isOutUser.equals(user.getIsOutUser())){
					children.add(user);
				}
			});

            if (org.getChildren().size()>0){
                setUserToOrg(org.getChildren(), allUser, isOutUser);
            }
			org.setChildren(children);
        });
        return allOrg;
    }

	private List<OrgUserVO> getAllOrg(String pid){
		List<OrgUserVO> allOrg = tBrainGroupMapper.getAllOrg();
		allOrg.forEach(all -> {
			if (!"".equals(all.getParentId())){
				all.setId(pid.equals("1")?"nb"+pid+all.getId():"wb"+pid+all.getId());
				all.setParentId(pid.equals("1")?"nb"+pid+all.getParentId():"wb"+pid+all.getParentId());
			}
		});
		List<OrgUserVO> parentOrg = getParentOrg(allOrg,pid);
		List<OrgUserVO> childrenOrg = getChildrenOrg(allOrg, parentOrg, pid);
		return childrenOrg;
	}

	private List<OrgUserVO> getParentOrg(List<OrgUserVO> allOrg, String pid){
		List<OrgUserVO> parentOrg = new ArrayList<>();
		allOrg.forEach(org -> {
			if("".equals(org.getParentId())){
				org.setParentId(pid.equals("1")?"1nb":"2wb");
				if (pid.equals("1")){
					org.setId("nb"+pid+org.getId());
				}else {
					org.setId("wb"+pid+org.getId());
				}
				parentOrg.add(org);
			}
		});
		return parentOrg;
	}

	private List<OrgUserVO> getChildrenOrg(List<OrgUserVO> allList,List<OrgUserVO> parentList, String pid){
		parentList.forEach(parent -> {
			List<OrgUserVO> childrenList = new ArrayList<>();
			allList.forEach(all -> {
				if(parent.getId().equals(all.getParentId())){
					childrenList.add(all);
				}
			});
			parent.setChildren(getChildrenOrg(allList,childrenList,pid));
		});
		return parentList;
	}

	@Override
	public int delBygroupId(String groupId) {
		return tBrainGroupMapper.delBygroupId(groupId);
	}

	@Override
	public int delByUserid(String userId) {
		return tBrainGroupMapper.delByUserid(userId);
	}

	@Override
	public int saveUserGroup(TBrainUserGroup tBrainUserGroup) {
		return tBrainGroupMapper.saveUserGroup(tBrainUserGroup);
	}
}
