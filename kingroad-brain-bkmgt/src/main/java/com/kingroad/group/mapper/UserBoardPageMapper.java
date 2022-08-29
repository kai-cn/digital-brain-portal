package com.kingroad.group.mapper;

import com.kingroad.group.domain.UserBoardPage;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Component;
import tk.mybatis.mapper.common.Mapper;

import java.util.List;

/**
 * UserBoardPageMapper Description
 *
 * @author 59986
 * @date 2022-08-26 14:52
 */
@org.apache.ibatis.annotations.Mapper
@Component(value = "userBoardPageMapper")
public interface UserBoardPageMapper extends Mapper<UserBoardPage> {

    String selectStr = "select p.id, p.page_name, p.page_type, p.page_action, p.page_image, p.page_desc, p.page_script, " +
            "b.id board_id, b.board_name, b.is_home_page from t_brain_user_group gu " +
            "inner join t_brain_board_setting bs on gu.group_id = bs.group_id " +
            "inner join t_brain_board b on bs.board_id = b.id " +
            "inner join t_brain_page p on bs.page_id = p.id ";

    String whereStr = "<where> gu.user_id = #{userId} and b.board_status = 1 " +
            "<if test='isHomePage != null'> and b.is_home_page = #{isHomePage} </if> " +
            "</where>";

    /**
     * 查询用户拥有的群组页面
     * @param isHomePage 是否首页
     * @param userId 用户id
     * @return list
     */
    @Select({"<script> ", selectStr, whereStr, "</script>"})
    List<UserBoardPage> getUserBoardPage(@Param("isHomePage") Integer isHomePage, @Param("userId") String userId);

}
