package com.kingroad.group.service;

import com.kingroad.group.domain.OrgOrg;
import com.kingroad.group.domain.OrgUserVO;
import com.kingroad.group.domain.TBrainUserGroup;
import com.kuiren.common.mybatis.service.IMyBatisBaseService;
import com.kingroad.group.domain.TBrainGroup;

import java.util.List;

public interface TBrainGroupService extends IMyBatisBaseService<TBrainGroup,String> {

    /**
     * 设置默认群组
     *
     * @param id
     */
    public int setDefaultGroup(String id);

    public List<OrgUserVO> getUserNotInGroup(String id);

    public List<OrgUserVO> getUserByGroupId(String id);

    public int delBygroupId(String groupId);

    public int delByUserid(String userId);

    public int saveUserGroup(TBrainUserGroup tBrainUserGroup);
}

