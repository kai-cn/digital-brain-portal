package com.kingroad.group.controller;

import com.kingroad.group.domain.UserBoardPage;
import com.kingroad.group.service.IUserBoardPageService;
import com.kuiren.auth.AuthContext;
import com.kuiren.auth.User;
import com.kuiren.common.easyui.RetData;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

/**
 * UserBoardPageController Description
 *
 * @author 59986
 * @date 2022-08-26 14:47
 */
@Slf4j
@Api(tags = "用户群组权限")
@RestController
@RequestMapping({"/permission/user"})
public class UserBoardPageController {

    @Resource
    IUserBoardPageService userBoardPageService;

    @ApiOperation(value = "获取用户所拥有的版块页面")
    @RequestMapping(method = {RequestMethod.GET}, value = "getPages")
    public RetData getGroupPage(@RequestParam(value = "isHomePage", required = false) Integer isHomePage){
        List<UserBoardPage> userBoardPage;
        User user = AuthContext.getCurrentUser();
        try {
            if(null == isHomePage)
            {
                isHomePage = 1;
            }
            userBoardPage = userBoardPageService.getUserBoardPage(isHomePage, user.getUserId());
        }catch (Exception e)
        {
            log.error(e.getMessage(), e);
            return RetData.error(500,"未处理错误：" + e.getMessage());
        }

        return RetData.succuess(userBoardPage);
    }
}
