package com.kingroad.page.service;

import com.kingroad.board.domain.TBrainBoard;
import com.kingroad.board.domain.TBrainBoardSetting;
import com.kuiren.common.mybatis.service.IMyBatisBaseService;
import com.kingroad.page.domain.TBrainPage;

import java.util.List;
import java.util.Map;

public interface TBrainPageService extends IMyBatisBaseService<TBrainPage,String> {


    List<TBrainPage> findByPageName(String tableName, String pageName);

    List<TBrainPage> findPagesByBoardId(String tableName, String boardId);

    List<Map<String,String>> findAllPage(String tableName, Integer pageSize, Integer pageNumber);

    TBrainPage findByPageNameAndBoardId(String tableName, String pageName, String boardId);

    TBrainPage findById(String tableName, String id);

    List<TBrainBoardSetting> findTBrainBoardSettingById(String tableName, String pageId);

    int updateBoardId(String tableName, String boardId);

    void deleteTBrainBoardSetting(String tableName, String pageId);

    int saveNew(TBrainPage tBrainPage);

    void deletePage(String tableName, String pageId);

    void deleteDefaultPage(String tableName, String pageId);

    TBrainBoard findBoardById(String boarIdOld);
}

