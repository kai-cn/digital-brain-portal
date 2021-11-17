package com.kingroad.brainui.service.impl;

import com.kingroad.brainui.domain.JurisdictionVO;
import com.kingroad.brainui.mapper.BrainUIMapper;
import com.kingroad.brainui.service.BrainUIService;
import com.kingroad.page.domain.TBrainPage;
import com.kuiren.common.dao.JdbcTemplateDao;
import com.kuiren.common.mybatis.mapper.BaseMapper;
import com.kuiren.common.mybatis.service.MyBatisBaseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service("brainUIServiceImpl")
public class BrainUIServiceImpl implements BrainUIService {
	@Autowired
	BrainUIMapper brainUIMapper;

	@Override
	public List<JurisdictionVO> getUserByGroupId(String userId, int boardType) {
		List<JurisdictionVO> jurisdictionVOS = new ArrayList<>();
		String groupId;
		groupId = brainUIMapper.selectGroup(userId);
		if (groupId == null){
			groupId = brainUIMapper.selectDefaultGroup();
		}
		final String string = groupId;
		if (groupId == null){
			return jurisdictionVOS;
		}else {
			jurisdictionVOS = brainUIMapper.selectBoardByGroupId(groupId,boardType);
			jurisdictionVOS.forEach(dto ->{
				TBrainPage page = brainUIMapper.selectPageByGroupIdAndBoardId(string,dto.getId());
				if (page == null){
					page = brainUIMapper.selectPageDefaultByBoardId(dto.getId());
				}
				dto.setPage(page);
			});
			jurisdictionVOS = getParent(jurisdictionVOS);
		}
		return jurisdictionVOS;
	}


	public List<JurisdictionVO> getParent(List<JurisdictionVO> jurisdictionVOS){
		Set<JurisdictionVO> vos = new HashSet<>();
		jurisdictionVOS.forEach(dto -> {
			JurisdictionVO jurisdictionVO = brainUIMapper.selectBoardByParentId(dto.getBoardParentId());
			if (jurisdictionVO!=null){
				vos.add(jurisdictionVO);
			}
		});
		if (vos.size()>0){
			vos.forEach(vo -> {
				List<JurisdictionVO> list = new ArrayList<>();
				jurisdictionVOS.forEach(dto -> {
					if (vo.getId().equals(dto.getBoardParentId())){
						list.add(dto);
					}
				});
				vo.setChildren(list);
			});
			return getParent(new ArrayList<>(vos));
		}else {
			return jurisdictionVOS;
		}
	}

}
