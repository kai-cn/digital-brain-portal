package com.kingroad.group.controller;

import com.kingroad.group.domain.XtUser;
import com.kingroad.group.service.XtUserService;
import com.kuiren.common.easyui.EuiPage;
import com.kuiren.common.easyui.JsonRequestContext;
import com.kuiren.common.easyui.RetData;
import com.kuiren.common.json.JsonCreator;
import com.kuiren.common.page.Page;
import com.kuiren.common.util.JdbcUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@Api(tags = "人员设置左右分页")
@RestController
@RequestMapping({"/group/xtUser"})
public class XtUserController {
    @Autowired
    protected XtUserService xtUserService;

    @ApiOperation(value = "分页查询左")
    @RequestMapping(method = {RequestMethod.GET}, value = "pageDataListLeft")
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
            log.error("xtUser 中的 pageDataListLeft ERROR", e);
        }
        JsonCreator jc = new JsonCreator().setDateFormat("yyyy-MM-dd hh:mm:ss");
        JsonRequestContext.setJsonCreator(jc);
        return up;
    }

	@ApiOperation(value = "分页查询右")
	@RequestMapping(method = {RequestMethod.GET}, value = "pageDataListRight")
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
			log.error("xtUser 中的 pageDataListRight ERROR", e);
		}
		JsonCreator jc = new JsonCreator().setDateFormat("yyyy-MM-dd hh:mm:ss");
		JsonRequestContext.setJsonCreator(jc);
		return up;
	}

    @ApiOperation(value = "根据id获取对象")
    @RequestMapping(method = {RequestMethod.GET, RequestMethod.POST}, value = "getXtUserById")
    @ResponseBody
    public RetData getXtUserById(String id) {
        XtUser xtUser;
        try {
            xtUser = xtUserService.findById(id);
        } catch (Exception e) {
            log.error("xtUser 中的 getXtUserById ERROR", e);
            return RetData.error(500,"未处理错误：" + e.getMessage());
        }
        return RetData.succuess(xtUser);
    }
}

