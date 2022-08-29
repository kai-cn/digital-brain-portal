package com.kingroad.group.service.impl;

import com.kingroad.group.domain.UserBoardPage;
import com.kingroad.group.mapper.UserBoardPageMapper;
import com.kingroad.group.service.IUserBoardPageService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * UserBoardPageServiceImpl Description
 *
 * @author 59986
 * @date 2022-08-26 15:39
 */
@Service
public class UserBoardPageServiceImpl implements IUserBoardPageService {

    @Resource
    private UserBoardPageMapper userBoardPageMapper;

    @Override
    public List<UserBoardPage> getUserBoardPage(Integer isHomePage, String userId) {
        return userBoardPageMapper.getUserBoardPage(isHomePage, userId);
    }
}
