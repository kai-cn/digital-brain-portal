package com.kingroad.boardSetting.service;

import com.kuiren.common.mybatis.service.IMyBatisBaseService;
import com.kingroad.boardSetting.domain.TBrainBoardSetting;

public interface TBrainBoardSettingService extends IMyBatisBaseService<TBrainBoardSetting,String> {
    TBrainBoardSetting findByBoardId(String boardId);
}

