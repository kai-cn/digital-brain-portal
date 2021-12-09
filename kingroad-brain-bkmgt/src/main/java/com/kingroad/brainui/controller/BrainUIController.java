package com.kingroad.brainui.controller;

import com.kingroad.brainui.domain.JurisdictionVO;
import com.kingroad.brainui.service.BrainUIService;
import com.kuiren.auth.AuthContext;
import com.kuiren.common.easyui.RetData;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;
import java.util.Objects;

@Controller("BrainUIController")
@RequestMapping({"/brainUI"})
@Slf4j
public class BrainUIController {
	@Autowired
	protected BrainUIService brainUIService;

	@ApiOperation(value = "获取当前登录用户的板块页面权限")
	@RequestMapping(method = {RequestMethod.GET}, value = "getJurisdiction")
	@ResponseBody
	public RetData getOrgUserVOListRight(String boardType) {
		List<JurisdictionVO> jurisdictionVO;
		try {
			String userId = Objects.requireNonNull(AuthContext.getCurrentUser()).getUserId();
			jurisdictionVO = brainUIService.getUserByGroupId(userId,boardType);
		} catch (Exception e){
			log.error("brainUI 中的 getJurisdiction ERROR",e);
			return RetData.error(500,"未处理错误：" + e.getMessage());
		}
		return RetData.succuess(jurisdictionVO);
	}
}

