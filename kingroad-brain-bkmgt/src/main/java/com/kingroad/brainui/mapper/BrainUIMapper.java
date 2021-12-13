package com.kingroad.brainui.mapper;

import com.kingroad.board.domain.TBrainBoard;
import com.kingroad.brainui.domain.JurisdictionVO;
import com.kingroad.page.domain.TBrainPage;
import com.kuiren.common.mybatis.mapper.BaseMapper;
import com.kuiren.common.page.Page;
import org.apache.ibatis.annotations.*;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

/**
 * 群组管理
 *
 * @author jiaokunpeng
 * @date 2021-11-11 14:30:41
 */

@Mapper
@Component(value = "brainUIMapper")
public interface BrainUIMapper {

    @Select({"select group_id from t_brain_user_group where user_id = #{userId}"})
    String selectGroup(@Param("userId") String userId);

    @Select({"select id from t_brain_group where is_default = 1"})
    String selectDefaultGroup();

    @Select({"select * from t_brain_board where board_status = 1 and board_type = #{boardType} and id in(select board_id from t_brain_board_setting where group_id = #{groupId})"})
    List<JurisdictionVO> selectBoardByGroupId(@Param("groupId") String groupId, @Param("boardType") String boardType);

    @Select({"select * from t_brain_page where id = (select page_id from t_brain_board_setting where group_id = #{groupId} and board_id = #{boardId})"})
    TBrainPage selectPageByGroupIdAndBoardId(@Param("groupId") String groupId, @Param("boardId") String boardId);

    @Select({"select * from t_brain_page where id = (select board_default_page_id from t_brain_board where id = #{boardId})"})
    TBrainPage selectPageDefaultByBoardId(@Param("boardId") String id);

    @Select({"<script>",
            "select * from t_brain_board where id = #{boardParentId} and id not in ",
            "<foreach collection='ids' item='e' index='index' open='(' separator = ',' close=')' > #{e} </foreach>",
            "</script>"})
    JurisdictionVO selectBoardByParentId(@Param("boardParentId") String boardParentId, @Param("ids") List<String> ids);
}

