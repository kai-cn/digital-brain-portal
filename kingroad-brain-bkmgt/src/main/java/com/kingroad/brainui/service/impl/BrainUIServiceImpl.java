package com.kingroad.brainui.service.impl;

import com.kingroad.brainui.domain.JurisdictionVO;
import com.kingroad.brainui.mapper.BrainUIMapper;
import com.kingroad.brainui.service.BrainUIService;
import com.kingroad.page.domain.TBrainPage;
import com.kingroad.util.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

@Service("brainUIServiceImpl")
public class BrainUIServiceImpl implements BrainUIService {
	@Autowired
	BrainUIMapper brainUIMapper;

	@Override
	public List<JurisdictionVO> getUserByGroupId(String userId, String boardType) {
		List<JurisdictionVO> jurisdictionVOS = new ArrayList<>();
		String groupId = brainUIMapper.selectGroup(userId);
		if (StringUtils.isEmpty(groupId)){
			groupId = brainUIMapper.selectDefaultGroup();
		}
		final String string = groupId;
		if (StringUtils.isEmpty(groupId)){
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
			Set<JurisdictionVO> voSet = getAllParent(new HashSet<>(jurisdictionVOS));
			ArrayList<JurisdictionVO> list = new ArrayList<>(voSet);
			List<JurisdictionVO> parent = getParent(list);
			jurisdictionVOS = setChildren(list, parent);
		}
		return orderVO(jurisdictionVOS);
	}

	public List<JurisdictionVO> orderVO(List<JurisdictionVO> jurisdictionVOS){
		List<JurisdictionVO> collect = jurisdictionVOS.stream().sorted(Comparator.comparing(JurisdictionVO::getBoardIndex)).collect(Collectors.toList());
		for (JurisdictionVO dto:collect) {
			List<JurisdictionVO> children = dto.getChildren();
			if (children != null){
				dto.setChildren(orderVO(children));
			}
		}
		return collect;
	}

	public Set<JurisdictionVO> getAllParent(Set<JurisdictionVO> jurisdictionVOS){
		List<String> ids = new ArrayList<>();
		jurisdictionVOS.forEach(dto -> {
			ids.add(dto.getId());
		});
		AtomicInteger flag = new AtomicInteger(jurisdictionVOS.size());
		Set<JurisdictionVO> newSet = new HashSet<>();
		jurisdictionVOS.forEach(dto -> {
			JurisdictionVO jurisdictionVO = brainUIMapper.selectBoardByParentId(dto.getBoardParentId(),ids);
			if (jurisdictionVO!=null){
				flag.getAndIncrement();
				newSet.add(jurisdictionVO);
			}
		});
		jurisdictionVOS.addAll(newSet);
		if (flag.get()>jurisdictionVOS.size()){
			return getAllParent(jurisdictionVOS);
		}else {
			return jurisdictionVOS;
		}
	}

	private List<JurisdictionVO> getParent(List<JurisdictionVO> allOrg) {
		List<JurisdictionVO> parentOrg = new ArrayList<>();
		allOrg.forEach(org -> {
			if (StringUtils.isEmpty(org.getBoardParentId())) {
				parentOrg.add(org);
			}
		});
		return parentOrg;
	}

	private List<JurisdictionVO> setChildren(List<JurisdictionVO> allList, List<JurisdictionVO> parentList) {
		parentList.forEach(parent -> {
			List<JurisdictionVO> childrenList = new ArrayList<>();
			allList.forEach(all -> {
				if (parent.getId().equals(all.getBoardParentId())) {
					childrenList.add(all);
				}
			});
			parent.setChildren(setChildren(allList, childrenList));
		});
		return parentList;
	}

}
