package com.kingroad.group.service.impl;

import com.kingroad.group.domain.*;
import com.kingroad.group.mapper.TBrainGroupMapper;
import com.kingroad.util.StringUtils;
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
public class TBrainGroupServiceImpl extends MyBatisBaseService<TBrainGroup, String> implements TBrainGroupService {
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
    public List<OrgOrg> getOrgTree() {
        List<OrgOrg> allOrg = tBrainGroupMapper.getAllOrg();
        List<OrgOrg> parentOrg = getParentOrg(allOrg);
        List<OrgOrg> OrgTree = setChildrenOrg(allOrg, parentOrg);
        return OrgTree;
    }

    @Override
    public List<TBrainGroup> getAllGroup() {
        return tBrainGroupMapper.getAllGroup();
    }

    @Transactional
    @Override
    public int deleteById(String id) {
        tBrainGroupMapper.deleteGroup(id);
        tBrainGroupMapper.deleteUserGroup(id);
        tBrainGroupMapper.deleteBoardSetting(id);
        return 1;
    }

    @Transactional
    @Override
    public int setUserToGroup(List<TBrainUserGroup> saveList, List<TBrainUserGroup> delList) {
        if (delList.size()>0){
            tBrainGroupMapper.deleteUserGroupByUserIds(delList);
        }
        if (saveList.size()>0){
            tBrainGroupMapper.deleteUserGroupByUserIds(saveList);
            tBrainGroupMapper.insertUserGroup(saveList);
        }
        return 0;
    }

    @Override
    public List<TBrainUserGroup> selectUser(List<TBrainUserGroup> saveList, String nowGroupId) {
        return tBrainGroupMapper.selectUser(saveList,nowGroupId);
    }

    private List<OrgOrg> getParentOrg(List<OrgOrg> allOrg) {
        List<OrgOrg> parentOrg = new ArrayList<>();
        allOrg.forEach(org -> {
            if (StringUtils.isEmpty(org.getParentId())) {
                parentOrg.add(org);
            }
        });
        return parentOrg;
    }

    private List<OrgOrg> setChildrenOrg(List<OrgOrg> allList, List<OrgOrg> parentList) {
        parentList.forEach(parent -> {
            List<OrgOrg> childrenList = new ArrayList<>();
            allList.forEach(all -> {
                if (parent.getId().equals(all.getParentId())) {
                    childrenList.add(all);
                }
            });
            parent.setChildren(setChildrenOrg(allList, childrenList));
        });
        return parentList;
    }
}
