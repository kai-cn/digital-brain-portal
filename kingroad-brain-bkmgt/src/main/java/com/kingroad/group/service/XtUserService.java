package com.kingroad.group.service;

import com.kuiren.common.mybatis.service.IMyBatisBaseService;
import com.kingroad.group.domain.XtUser;
import com.kuiren.common.page.Page;

public interface XtUserService extends IMyBatisBaseService<XtUser, String> {
    Page<XtUser> findPageLeft(Page<XtUser> page, String nowGroupId);

    Page<XtUser> findPageRight(Page<XtUser> page, String nowGroupId);
}

