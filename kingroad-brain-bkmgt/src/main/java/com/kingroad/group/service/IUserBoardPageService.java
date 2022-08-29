package com.kingroad.group.service;

import com.kingroad.group.domain.UserBoardPage;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * IUserBoardPageService Description
 *
 * @author 59986
 * @date 2022-08-26 15:38
 */
public interface IUserBoardPageService {

    /**
     * 查询用户拥有的群组页面
     * @param isHomePage 是否首页
     * @param userId 用户id
     * @return list
     */
    List<UserBoardPage> getUserBoardPage(Integer isHomePage, String userId);
}
