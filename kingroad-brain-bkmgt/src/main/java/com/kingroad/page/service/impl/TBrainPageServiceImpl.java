package com.kingroad.page.service.impl;

import com.github.pagehelper.PageHelper;
import com.kingroad.board.domain.TBrainBoard;
import com.kingroad.board.domain.TBrainBoardSetting;
import com.kingroad.page.mapper.TBrainPageMapper;
import com.kuiren.common.dao.JdbcTemplateDao;
import com.kuiren.common.mybatis.mapper.BaseMapper;
import com.kuiren.common.mybatis.service.MyBatisBaseService;
import com.kingroad.page.domain.TBrainPage;
import com.kingroad.page.service.TBrainPageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service("tBrainPageServiceImpl")
@Transactional
public class TBrainPageServiceImpl extends MyBatisBaseService<TBrainPage, String> implements TBrainPageService {
    public TBrainPageServiceImpl() {
        super();
        objClz = TBrainPage.class;
    }

    @Autowired
    @Override
    public void setBaseMapper(@Qualifier("tBrainPageMapper") BaseMapper<TBrainPage> mapper) {
        super.setBaseMapper(mapper);
        this.baseMapper = mapper;
    }

    @Autowired
    @Override
    public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
        super.setJdbcTemplate(jdbcTemplate);
        jdbcDao = new JdbcTemplateDao<>(jdbcTemplate, TBrainPage.class);
    }

    @Autowired
    TBrainPageMapper tBrainPageMapper;


    @Override
    public List<TBrainPage> findByPageName(String tableName, String pageName) {
        return tBrainPageMapper.findByPageName(pageName);
    }

    @Override
    public List<TBrainPage> findPagesByBoardId(String tableName, String boardId) {
        return tBrainPageMapper.findPagesByBoardId(boardId);
    }

    @Override
    public List<Map<String,String>> findAllPage(String tableName, Integer pageSize, Integer pageNumber) {
        PageHelper.startPage(pageNumber, pageSize);
        List<TBrainPage> list = tBrainPageMapper.findAll();
        List<Map<String,String>> mapList  = new ArrayList<>();
        for (TBrainPage tBrainPage : list) {
			Map<String, String> map = new HashMap<>();
			map.put("name", tBrainPage.getPageName());
			map.put("parent", tBrainPage.getBoardId());
			map.put("type", tBrainPage.getPageType().toString());
			if (tBrainPage.getPageAction() == null){
                map.put("action", "null");
            }else {
                map.put("action", tBrainPage.getPageAction());
            }

            if (tBrainPage.getPageImage() == null){
                map.put("imgPath", "null");
            }else {
                map.put("imgPath", tBrainPage.getPageImage());
            }

            if (tBrainPage.getPageDesc() == null){
                map.put("content", "null");
            }else {
                map.put("content", tBrainPage.getPageDesc());
            }
			mapList.add(map);
        }
        System.out.println(mapList.size());
        return mapList;
    }

    @Override
    public TBrainPage findByPageNameAndBoardId(String tableName, String pageName, String boardId) {
        return tBrainPageMapper.selectByPageNameAndBoardId(pageName,boardId);
    }


    public TBrainPage findById(String tableName,String id){
        return tBrainPageMapper.findById(id);
    }

    @Override
    public List<TBrainBoardSetting> findTBrainBoardSettingById(String tableName, String pageId) {
        return tBrainPageMapper.findTBrainBoardSettingById(pageId);
    }

    @Override
    public int updateBoardId(String tableName, String boardId) {
        return tBrainPageMapper.updateBoardId(boardId);
    }

    @Override
    public void deleteTBrainBoardSetting(String tableName, String pageId) {
        tBrainPageMapper.deleteTBrainBoardSetting(pageId);
    }

    public int saveNew(TBrainPage tBrainPage){
        return tBrainPageMapper.saveNew(tBrainPage.getId(),tBrainPage.getPageName(),tBrainPage.getPageType(),
                tBrainPage.getPageAction(),tBrainPage.getPageImage(),tBrainPage.getPageDesc(),tBrainPage.getPageScript()
        ,tBrainPage.getBoardId(),tBrainPage.getCreateUser(),tBrainPage.getCreateTime());
    }

    @Override
    public void deletePage(String tableName, String pageId) {
        tBrainPageMapper.deletePage(pageId);
    }

    @Override
    public void deleteDefaultPage(String tableName, String pageId) {
        tBrainPageMapper.deleteDefualtePage(pageId);
    }

    @Override
    public TBrainBoard findBoardById(String boarIdOld) {
        return tBrainPageMapper.selectBoard(boarIdOld);
    }

}
