package com.kingroad.board.service;

import com.kingroad.board.domain.TBrainBoard;
import com.kuiren.common.mybatis.service.IMyBatisBaseService;

import java.util.List;

public interface TBrainBoardService extends IMyBatisBaseService<TBrainBoard,String> {

    List<TBrainBoard> findByBoardType(String boardType, String groupId);

    int add(TBrainBoard tBrainBoard);

    List<TBrainBoard> findParentBoard(String boardType, String boardId);

    int deleteByBoardIds(String[] ids);
}







