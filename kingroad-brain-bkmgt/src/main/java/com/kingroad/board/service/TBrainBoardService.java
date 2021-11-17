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
    public int setDefaultPage(String id);


    List<TBrainBoard> findByBoardType(Integer boardType);


}







