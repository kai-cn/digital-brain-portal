package com.kingroad.board.service.impl;

import com.kingroad.board.domain.TBrainBoard;
import com.kingroad.board.domain.TBrainBoardSetting;
import com.kingroad.board.mapper.TBrainBoardMapper;
import com.kingroad.board.mapper.TBrainBoardSettingMapper;
import com.kingroad.board.service.TBrainBoardService;
import com.kingroad.util.StringUtils;
import com.kuiren.common.dao.JdbcTemplateDao;
import com.kuiren.common.mybatis.mapper.BaseMapper;
import com.kuiren.common.mybatis.service.MyBatisBaseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

/**
 * @author xiongleibiao
 */
@Service("tBrainBoardServiceImpl")
@Transactional
public class TBrainBoardServiceImpl extends MyBatisBaseService<TBrainBoard,String> implements TBrainBoardService {

	@Qualifier("tBrainBoardMapper")
	@Autowired
	private TBrainBoardMapper tBrainBoardMapper;

	public TBrainBoardServiceImpl() {
		super();
		objClz = TBrainBoard.class;
	}

	@Autowired
	@Override
	public void setBaseMapper(@Qualifier("tBrainBoardMapper") BaseMapper<TBrainBoard> mapper) {
		super.setBaseMapper(mapper);
		this.baseMapper = mapper;
	}

	@Autowired
	@Override
	public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
		super.setJdbcTemplate(jdbcTemplate);
		jdbcDao = new JdbcTemplateDao<>(jdbcTemplate, TBrainBoard.class);
	}

	@Override
	public List<TBrainBoard> findByBoardType(Integer boardType, String groupId) {
		/*查询所有*/
		List<TBrainBoard> boardList = tBrainBoardMapper.findByBoardType(boardType);
		if (groupId == "" || groupId == null){
			return buildTBrainBoardTree(boardList);
		}else {
			List<TBrainBoardSetting> brainBoardSettingList = tBrainBoardMapper.selectBoardSetting(groupId);
			boardList.forEach(board -> {
				board.setBoardDefaultPageId("");
				board.setBoardDefaultPageName("");
				brainBoardSettingList.forEach(boardSetting -> {
					if (board.getId().equals(boardSetting.getBoardId())){
						board.setBoardDefaultPageId(boardSetting.getPageId());
						board.setBoardDefaultPageName(boardSetting.getPageName());
					}
				});
			});
		}
		/*递归返回树*/
		return buildTBrainBoardTree(boardList);
	}

	@Override
	public int add(TBrainBoard tBrainBoard) {
		return tBrainBoardMapper.add(tBrainBoard);
	}

	/**
	 * 递归列表
	 */
	private void recursionFn(List<TBrainBoard> list, TBrainBoard brain){
		//获取子节点
		List<TBrainBoard> childList = getChildList(list, brain);
		brain.setChildren(childList);
		for (TBrainBoard tBrainBoard : childList) {
			if(hasChild(list, tBrainBoard)){
				recursionFn(list, tBrainBoard);
			}
		}
	}

	/**
	 * 获取子节点列表
	 */
	private List<TBrainBoard> getChildList(List<TBrainBoard> list, TBrainBoard tBrainBoard){
		List<TBrainBoard> tList = new ArrayList<TBrainBoard>();
		Iterator<TBrainBoard> iterator = list.iterator();
		while(iterator.hasNext()){
			TBrainBoard t = iterator.next();
			if(StringUtils.isNotNull(t.getBoardParentId()) && tBrainBoard.getId().equals(t.getBoardParentId())){
				tList.add(t);
			}
		}
		return tList;
	}

	public List<TBrainBoard> buildTBrainBoardTree(List<TBrainBoard> tBrainBoards) {

		//构建返回数组
		List<TBrainBoard> returnList = new ArrayList<TBrainBoard>();
		//创建数组存放全查数据中的id
		List<String> tempList = new ArrayList<String>();
		for (TBrainBoard brain : tBrainBoards) {
			tempList.add(brain.getId());
		}
		//遍历全查出的对象
		for(Iterator<TBrainBoard> iterator = tBrainBoards.iterator(); iterator.hasNext();){
			TBrainBoard brain = iterator.next();
			//如果是顶级节点,则遍历
			if(!tempList.contains(brain.getBoardParentId())){
				recursionFn(tBrainBoards, brain);
				returnList.add(brain);
			}
			if(returnList.isEmpty()){
				returnList = tBrainBoards;
			}
		}
		return returnList;
	}

	/**
	 * 判断是否有子节点
	 */
	private boolean hasChild(List<TBrainBoard> list, TBrainBoard tBrainBoard){
		return getChildList(list, tBrainBoard).size()>0 ? true : false;
	}
}







