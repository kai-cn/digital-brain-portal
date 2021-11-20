package com.kingroad.board.service.impl;

import com.kingroad.board.domain.TBrainBoard;
import com.kingroad.board.domain.TBrainBoardSetting;
import com.kingroad.board.mapper.TBrainBoardMapper;
import com.kingroad.board.mapper.TBrainBoardSettingMapper;
import com.kingroad.board.service.TBrainBoardSettingService;
import com.kuiren.common.dao.JdbcTemplateDao;
import com.kuiren.common.mybatis.mapper.BaseMapper;
import com.kuiren.common.mybatis.service.MyBatisBaseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service("tBrainBoardSettingServiceImpl")
@Transactional
public class TBrainBoardSettingServiceImpl extends MyBatisBaseService<TBrainBoardSetting,String> implements TBrainBoardSettingService {
	@Autowired
	private TBrainBoardMapper tBrainBoardMapper;

	static Set<String> id;

	public TBrainBoardSettingServiceImpl() {
		super();
		objClz = TBrainBoardSetting.class;
	}

	@Autowired
	TBrainBoardSettingMapper tBrainBoardSettingMapper;

	@Override
	public void setBaseMapper(@Qualifier("tBrainBoardSettingMapper") BaseMapper<TBrainBoardSetting> mapper) {
		super.setBaseMapper(mapper);
		this.baseMapper = mapper;
	}

	@Autowired
	@Override
	public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
		super.setJdbcTemplate(jdbcTemplate);
		jdbcDao = new JdbcTemplateDao<>(jdbcTemplate, TBrainBoardSetting.class);
	}

	@Override
	public List<TBrainBoardSetting> findByBoardId(String boardId) {
		id = new HashSet<>();
		List<TBrainBoard> allBoard = tBrainBoardMapper.findAll();
		List<TBrainBoard> parentBoard = new ArrayList<>();
		allBoard.forEach(all -> {
			if(all.getId().equals(boardId)){
				parentBoard.add(all);
				id.add(all.getId());
			}
		});
		setChildrenBoard(allBoard,parentBoard);
		return tBrainBoardSettingMapper.findByBoardId(new ArrayList<>(id));
	}

	@Override
	public List<TBrainBoardSetting> findByGroupIdAndBoardId(TBrainBoardSetting tBrainBoardSetting) {
		return tBrainBoardSettingMapper.findByGroupIdAndBoardId(tBrainBoardSetting);
	}

	@Override
	public int add(TBrainBoardSetting tBrainBoardSetting) {
		return tBrainBoardSettingMapper.add(tBrainBoardSetting);
	}

	@Override
	public int updateSetting(TBrainBoardSetting tBrainBoardSetting) {
		return tBrainBoardSettingMapper.updateSetting(tBrainBoardSetting);
	}

	@Override
	public int deleteItem(String groupId, String boardId) {
		return tBrainBoardSettingMapper.deleteItem(groupId,boardId);
	}

	private List<TBrainBoard> setChildrenBoard(List<TBrainBoard> boardList, List<TBrainBoard> parentList) {
		parentList.forEach(parent -> {
			List<TBrainBoard> childrenList = new ArrayList<>();
			boardList.forEach(all -> {
				if(parent.getId().equals(all.getBoardParentId())){
					id.add(all.getId());
					childrenList.add(all);
				}
			});
			parent.setChildren(setChildrenBoard(boardList,childrenList));
		});
		return parentList;
	}
}
