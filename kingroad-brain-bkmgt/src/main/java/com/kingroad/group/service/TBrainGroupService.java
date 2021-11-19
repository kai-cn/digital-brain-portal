package com.kingroad.group.service;

import com.kingroad.group.domain.OrgOrg;
import com.kingroad.group.domain.TBrainUserGroup;
import com.kuiren.common.mybatis.service.IMyBatisBaseService;
import com.kingroad.group.domain.TBrainGroup;

import java.util.List;

public interface TBrainGroupService extends IMyBatisBaseService<TBrainGroup, String> {

    /**
     * 设置默认群组
     *
     * @param id
     */
    public int setDefaultGroup(String id);

    public List<OrgOrg> getOrgTree();

    public List<TBrainGroup> getAllGroup();

    @Override
    public int deleteById(String id);

    public int setUserToGroup(List<TBrainUserGroup> saveList, List<TBrainUserGroup> delList);

    List<TBrainUserGroup> selectUser(List<TBrainUserGroup> saveList, String nowGroupId);
}

