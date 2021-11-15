package com.kingroad.group.service;

import com.kingroad.group.domain.XtUser;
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

    public List<XtUser> getUserNotInGroup(XtUser xtUser);

    public List<XtUser> getUserByGroupId(String id, XtUser xtUser);
}

