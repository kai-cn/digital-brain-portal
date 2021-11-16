package com.kingroad.board.service.impl;

import com.kingroad.board.domain.TBrainBoard;
import com.kingroad.board.mapper.TBrainBoardMapper;
import com.kingroad.board.service.TBrainBoardService;
import com.kingroad.util.StringUtils;
import com.kuiren.common.dao.JdbcTemplateDao;
import com.kuiren.common.mybatis.mapper.BaseMapper;
import com.kuiren.common.mybatis.service.MyBatisBaseService;
import net.sf.json.JSONArray;
import net.sf.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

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
	@Transactional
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
			TBrainBoard brain = (TBrainBoard)iterator.next();
			//如果是顶级节点,则遍历
			if(!tempList.contains(brain.getBoardParentId())){
				recursionFn(tBrainBoards, brain);
				returnList.add(brain);
			}
			if(returnList.isEmpty()){
				returnList = tBrainBoards;
			}
		}
		JSONArray jsonArray = JSONArray.fromObject(returnList);
		for (int i = 0; i < jsonArray.size(); i++) {
			net.sf.json.JSONObject json = (net.sf.json.JSONObject) jsonArray.get(i);

			//移除外层空子节点
			if("[]".equals(json.getString("children"))){
				json.remove("createTime");
				json.remove("createUser");
				json.remove("children");
				jsonArray.remove(i);
				jsonArray.add(i,json);
			}else if(!"[]".equals(json.getString("children"))){//移除内层空子节点
				JSONArray children =  JSONArray.fromObject(json.get("children"));
				children.remove("createTime");
				children.remove("createUser");
				for (int j = 0; j < children.size(); j++) {
					JSONObject cJson = (JSONObject) children.get(j);
					if("[]".equals(cJson.getString("children"))){
						cJson.remove("createTime");
						cJson.remove("createUser");
						cJson.remove("children");
						((JSONObject) jsonArray.get(j)).put("children",cJson);
					}
				}
			}
		}

		return jsonArray;
	}

	@Override
	@Transactional
	public int setDefaultPage(String id) {
		tBrainBoardMapper.removeDefaultPage();
		return tBrainBoardMapper.setDefaultPage(id);
	}

	@Override
	public List<TBrainBoard> findByBoardType(Integer boardType) {
		return tBrainBoardMapper.findByBoardType(boardType);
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
//			if(StringUtils.isNotNull(t.getBoardParentId()) && tBrainBoard.getId().equals(t.getBoardParentId())){
			if(StringUtils.isNotNull(t.getBoardParentId()) && tBrainBoard.getId().equals(t.getBoardParentId())){
				tList.add(t);
			}
		}
		return tList;
	}

	/**
	 * 判断是否有子节点
	 */
	private boolean hasChild(List<TBrainBoard> list, TBrainBoard tBrainBoard){
		return getChildList(list, tBrainBoard).size()>0 ? true : false;
	}
}







