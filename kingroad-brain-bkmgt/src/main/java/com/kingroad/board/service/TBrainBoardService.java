package com.kingroad.board.service;

import com.kingroad.board.domain.TBrainBoard;
import com.kuiren.common.mybatis.service.IMyBatisBaseService;

import java.util.List;

public interface TBrainBoardService extends IMyBatisBaseService<TBrainBoard,String> {



    /**
     * 构建树结构
     *
     * @return*/
    public List<TBrainBoard> buildTBrainBoardTree(List<TBrainBoard> tBrainBoard);

    /**
     * 设置默认页面
     * */
    int setDefaultPage(String id, String boardDefaultPageId);


    List<TBrainBoard> findByBoardType(Integer boardType, String groupId);


    int add(TBrainBoard tBrainBoard);
}







