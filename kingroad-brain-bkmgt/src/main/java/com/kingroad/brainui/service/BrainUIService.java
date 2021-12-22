package com.kingroad.brainui.service;

import com.kingroad.brainui.domain.JurisdictionVO;
import com.kuiren.common.mybatis.service.IMyBatisBaseService;

import java.util.List;

public interface BrainUIService {

    public List<JurisdictionVO> getUserByGroupId(String userId, String boardType);
}

