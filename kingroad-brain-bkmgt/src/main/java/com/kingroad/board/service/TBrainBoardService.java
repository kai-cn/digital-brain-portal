package com.kingroad.board.service;

import com.kingroad.board.domain.TBrainBoard;
import com.kuiren.common.mybatis.service.IMyBatisBaseService;

import java.util.List;

public interface TBrainBoardService extends IMyBatisBaseService<TBrainBoard,String> {

    /**
     * 查询板块管理数据
     */
    public List<TBrainBoard> selectTBrainList(TBrainBoard tBrainBoard);

    /**
     * 构建树结构
     * */
    public List<TBrainBoard> buildTBrainTree(List<TBrainBoard> tBrainBoards);

}







