package com.kingroad.board.service;

import com.kingroad.board.domain.TBrainBoardSetting;
import com.kuiren.common.mybatis.service.IMyBatisBaseService;

public interface TBrainBoardSettingService extends IMyBatisBaseService<TBrainBoardSetting,String> {

    TBrainBoardSetting findByBoardId(String boardId);

    String findPageId(String boardId);

    int add(TBrainBoardSetting tBrainBoardSetting);

    int deleteByPageId(String existPageId);

    int deleteItem(String boardId, String groupId);
}

