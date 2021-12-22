package com.kingroad.board.service;

import com.kingroad.board.domain.TBrainBoardSetting;
import com.kuiren.common.mybatis.service.IMyBatisBaseService;

import java.util.List;

public interface TBrainBoardSettingService extends IMyBatisBaseService<TBrainBoardSetting,String> {

    List<TBrainBoardSetting> findByBoardId(String boardId);

    List<TBrainBoardSetting> findByGroupIdAndBoardId(TBrainBoardSetting tBrainBoardSetting);

    int add(TBrainBoardSetting tBrainBoardSetting);

    int updateSetting(TBrainBoardSetting tBrainBoardSetting);

    int deleteItem(String groupId, String boardId);
}

