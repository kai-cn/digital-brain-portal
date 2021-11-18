package com.kingroad.group.controller;

import com.kuiren.auth.AuthContext;
import com.kuiren.common.easyui.EuiPage;
import com.kuiren.common.easyui.JsonRequestContext;
import com.kuiren.common.easyui.RetData;
import com.kuiren.common.json.JsonCreator;
import com.kuiren.common.page.Page;
import com.kuiren.common.util.JdbcUtil;
import com.kuiren.common.util.StringUtil;
import com.kingroad.group.domain.XtUser;
import com.kingroad.group.service.XtUserService;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.validation.Valid;
import java.util.Date;
import java.util.Objects;

@Controller("xtUserController")
@RequestMapping({"/group/xtUser"})
@Slf4j
public class XtUserController {
    @Autowired
    protected XtUserService xtUserService;


    @ApiOperation(value = "分页查询左")
    @RequestMapping(method = {RequestMethod.GET}, value = "pageDataListLeft")
    @ResponseBody
    public EuiPage<XtUser> pageDataListLeft(Integer pageSize, Integer pageNumber, XtUser xtUser, @Validated String nowGroupId) {
        EuiPage<XtUser> up = new EuiPage<>();
        try {
            Page<XtUser> page = new Page<>(pageSize);
            page.setPageNo(pageNumber);
            page.setMeta(JdbcUtil.distill(xtUser));
            page = xtUserService.findPageLeft(page,nowGroupId);
            up.setTotal(page.getTotalCount());
            up.setRows(page.getResult());
        } catch (Exception e) {
            log.error("xtUser 中的 pageDataList ERROR", e);
        }
        JsonCreator jc = new JsonCreator().setDateFormat("yyyy-MM-dd hh:mm:ss");
        JsonRequestContext.setJsonCreator(jc);
        return up;
    }

	@ApiOperation(value = "分页查询右")
	@RequestMapping(method = {RequestMethod.GET}, value = "pageDataListRight")
	@ResponseBody
	public EuiPage<XtUser> pageDataListRight(Integer pageSize, Integer pageNumber, XtUser xtUser, @Validated String nowGroupId) {
		EuiPage<XtUser> up = new EuiPage<>();
		try {
			Page<XtUser> page = new Page<>(pageSize);
			page.setPageNo(pageNumber);
			page.setMeta(JdbcUtil.distill(xtUser));
			page = xtUserService.findPageRight(page,nowGroupId);
			up.setTotal(page.getTotalCount());
			up.setRows(page.getResult());
		} catch (Exception e) {
			log.error("xtUser 中的 pageDataList ERROR", e);
		}
		JsonCreator jc = new JsonCreator().setDateFormat("yyyy-MM-dd hh:mm:ss");
		JsonRequestContext.setJsonCreator(jc);
		return up;
	}

    @ApiOperation(value = "根据id获取对象")
    @RequestMapping(method = {RequestMethod.GET, RequestMethod.POST}, value = "getXtUserById")
    @ResponseBody
    public RetData getXtUserById(String id) {
        XtUser xtUser = xtUserService.findById(id);
        return RetData.succuess(xtUser);
    }


}

