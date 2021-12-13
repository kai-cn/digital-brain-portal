package com.kingroad.board.service.impl;

import com.kingroad.board.domain.TBrainBoard;
import com.kingroad.board.domain.TBrainBoardSetting;
import com.kingroad.board.mapper.TBrainBoardMapper;
import com.kingroad.board.service.TBrainBoardService;
import com.kuiren.common.dao.JdbcTemplateDao;
import com.kuiren.common.mybatis.mapper.BaseMapper;
import com.kuiren.common.mybatis.service.MyBatisBaseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * @author xiongleibiao
 */
@Service("tBrainBoardServiceImpl")
@Transactional
public class TBrainBoardServiceImpl extends MyBatisBaseService<TBrainBoard,String> implements TBrainBoardService {

	static Set<String> id;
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
	public List<TBrainBoard> findByBoardType(String boardType, String groupId) {
		/*查询所有*/
		List<TBrainBoard> boardList = tBrainBoardMapper.findByBoardType(boardType);
		if (groupId==null || "".equals(groupId)){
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

	@Override
	public List<TBrainBoard> findParentBoard(String boardType, String boardId) {
		id = new HashSet<>();
		List<TBrainBoard> boardList = tBrainBoardMapper.findByBoardType(boardType);
		List<TBrainBoard> parentList = new ArrayList<>();
		boardList.forEach(board -> {
			if (board.getId().equals(boardId)){
				parentList.add(board);
				id.add(board.getId());
			}
		});
		//添加id
		setChildrenBoard(boardList, parentList);
		List<TBrainBoard> boardList2 = new ArrayList<>(boardList);
		Map<String, TBrainBoard> map = boardList.stream()
				.collect(Collectors.toMap(TBrainBoard::getId, Function.identity()));
		for (String s : id) {
			TBrainBoard tBrainBoard = map.get(s);
			if(tBrainBoard.getId().equals(s)){
				boardList2.remove(tBrainBoard);
			}
		}
//		for (TBrainBoard t : boardList) {
//			for (String s : id) {
//				if(s.equals(t.getId())){
//					boardList2.remove(t);
//				}
//			}
//		}
		return buildTBrainBoardTree(boardList2);
	}

	@Override
	public int deleteByBoardIds(String[] ids) {
		id = new HashSet<>();
		List<TBrainBoard> allBoard = tBrainBoardMapper.findAll();
		List<TBrainBoard> parentBoard = new ArrayList<>();
		allBoard.forEach(all -> {
			for (String s : ids) {
				if(all.getId().equals(s)){
					parentBoard.add(all);
					id.add(all.getId());
				}
			}
		});
		setChildrenBoard(allBoard,parentBoard);
		return tBrainBoardMapper.deleteBoardByIds(new ArrayList<>(id));
	}

	private List<TBrainBoard> getParentBoard(List<TBrainBoard> boardList,String boardId) {
		//构建以boardId为父节点的板块树
		List<TBrainBoard> parentList = new ArrayList<>();
		boardList.forEach(all -> {
			if(boardId.equals(all.getBoardParentId())){
				parentList.add(all);
			}
		});
		return parentList;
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
			if((t.getBoardParentId()!=null) && tBrainBoard.getId().equals(t.getBoardParentId())){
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







