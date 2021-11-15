package com.kingroad.page.service;

import com.github.pagehelper.PageInfo;
import com.kuiren.common.mybatis.service.IMyBatisBaseService;
import com.kingroad.page.domain.TBrainPage;

import java.util.List;
import java.util.Map;

public interface TBrainPageService extends IMyBatisBaseService<TBrainPage,String> {


    TBrainPage findByPageName(String tableName, String pageName);

    List<TBrainPage> findPagesByBoardId(String tableName,String boardId);

    List<Map<String,String>> findAllPage(String tableName, Integer pageSize, Integer pageNumber);
}

