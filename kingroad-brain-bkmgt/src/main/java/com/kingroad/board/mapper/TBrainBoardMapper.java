package com.kingroad.board.mapper;

import com.kingroad.board.domain.TBrainBoard;
import com.kingroad.board.domain.TBrainBoardSetting;
import com.kuiren.common.mybatis.mapper.BaseMapper;
import com.kuiren.common.page.Page;
import org.apache.ibatis.annotations.*;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * 版块管理表
 *
 * @author xiongleibiao
 * @date 2021-11-12 15:48:03
 */

@Mapper
@Component(value = "tBrainBoardMapper")
public interface TBrainBoardMapper extends BaseMapper<TBrainBoard> {

    public default Map<String, String> getPropColsMap() {
        return TBrainBoard.Fields.propColsMap;
    }

    String tableName = TBrainBoard.Fields.tableName;
    String PkName = TBrainBoard.Fields.PkName;
    String PkColName = TBrainBoard.Fields.PkColName;

    String whereStr = "<where> 1= 1 "
            + " <if test='page.meta.id != null and page.meta.id != \"\"'>and  a.id = #{page.meta.id}      </if>"
            + " <if test='page.meta.boardName != null and page.meta.boardName != \"\"'>and    a.board_name like concat('%',#{page.meta.boardName},'%')    </if>"
            + " <if test='page.meta.boardParentId != null and page.meta.boardParentId != \"\"'>and    a.board_parent_id like concat('%',#{page.meta.boardParentId},'%')    </if>"
            + " <if test='page.meta.boardLevel != null and page.meta.boardLevel != \"\"'>and  a.board_level = #{page.meta.boardLevel}      </if>"
            + " <if test='page.meta.boardType != null and page.meta.boardType != \"\"'>and  a.board_type = #{page.meta.boardType}      </if>"
            + " <if test='page.meta.boardAction != null and page.meta.boardAction != \"\"'>and  a.board_action = #{page.meta.boardAction}      </if>"
            + " <if test='page.meta.boardIndex != null and page.meta.boardIndex != \"\"'>and  a.board_index = #{page.meta.boardIndex}      </if>"
            + " <if test='page.meta.boardStatus != null and page.meta.boardStatus != \"\"'>and  a.board_status = #{page.meta.boardStatus}      </if>"
            + " <if test='page.meta.boardDesc != null and page.meta.boardDesc != \"\"'>and    a.board_desc like concat('%',#{page.meta.boardDesc},'%')    </if>"
            + " <if test='page.meta.boardDefaultPageId != null and page.meta.boardDefaultPageId != \"\"'>and    a.board_default_page_id like concat('%',#{page.meta.boardDefaultPageId},'%')    </if>"
            + " <if test='page.meta.boardScript != null and page.meta.boardScript != \"\"'>and    a.board_script like concat('%',#{page.meta.boardScript},'%')    </if>"
            + " <if test='page.meta.createUser != null and page.meta.createUser != \"\"'>and    a.create_user like concat('%',#{page.meta.createUser},'%')    </if>"
            + " <if test='page.meta.createTime != null and page.meta.createTime != \"\"'>and     a.create_time between #{page.meta.createTime} and DATE_ADD(#{page.meta.createTime},INTERVAL 1 DAY)   </if>"
            + " </where> ";
    String innerTableNames = " select  a.*  from " + tableName + "  a ";
    String countTableNames = " select count(*) from " + tableName + "  a ";
    String pageStr = " <if test='page.orderStr !=null'> order by #{page.orderStr} </if>"
            + " <if test='page.needPage ==true '>  limit #{page.startRow}, #{page.pageSize}  </if> ";

    // 所有的列名
    String allColumnName = " id, board_name, board_parent_id, board_level, board_type, board_action, board_index, board_status, board_desc, board_default_page_id, board_script, create_user, create_time";
    // 实体关联的所有属性名
    String allFieldsNameWithEntity = "#{e.id},#{e.boardName},#{e.boardParentId},#{e.boardLevel},#{e.boardType},#{e.boardAction},#{e.boardIndex},#{e.boardStatus},#{e.boardDesc},#{e.boardDefaultPageId},#{e.boardScript},#{e.createUser},#{e.createTime}";
    // 所有属性名
    String allFieldsName = " #{id},#{boardName},#{boardParentId},#{boardLevel},#{boardType},#{boardAction},#{boardIndex},#{boardStatus},#{boardDesc},#{boardDefaultPageId},#{boardScript},#{createUser},#{createTime}";
    // 所有列名属性名关联对
    String setColumnFeildsPair = "id = #{id},board_name = #{boardName},board_parent_id = #{boardParentId},board_level = #{boardLevel},board_type = #{boardType},board_action = #{boardAction},board_index = #{boardIndex},board_status = #{boardStatus},board_desc = #{boardDesc},board_default_page_id = #{boardDefaultPageId},board_script = #{boardScript},create_user = #{createUser},create_time = #{createTime}";

    @Select({"<script> ", innerTableNames, whereStr, pageStr, "</script>"})
    @Results({
            @Result(property = "id", column = "id"),
            @Result(property = "boardName", column = "board_name"),
            @Result(property = "boardParentId", column = "board_parent_id"),
            @Result(property = "boardLevel", column = "board_level"),
            @Result(property = "boardType", column = "board_type"),
            @Result(property = "boardAction", column = "board_action"),
            @Result(property = "boardIndex", column = "board_index"),
            @Result(property = "boardStatus", column = "board_status"),
            @Result(property = "boardDesc", column = "board_desc"),
            @Result(property = "boardDefaultPageId", column = "board_default_page_id"),
            @Result(property = "boardScript", column = "board_script"),
            @Result(property = "createUser", column = "create_user"),
            @Result(property = "createTime", column = "create_time"),
    })
    List<TBrainBoard> findByPage(@Param("page") Page<TBrainBoard> page);

    @Select({"<script>", countTableNames, whereStr, "</script>"})
    int countByPage(@Param("page") Page<TBrainBoard> page);

    @Insert({"<script>",
            "insert into ", tableName, " (" + allColumnName + " ) values ",
            "<foreach collection='eList' item='e' index='index' open='(' separator = '),(' close=')' > ", allFieldsNameWithEntity, "</foreach>",
            "</script>"})
    int insertDataList(@Param("eList") List<TBrainBoard> eList);

    @Update({"update ", tableName, "set " + setColumnFeildsPair, " where id = #{id}"
    })
    int update(TBrainBoard e);

    @Delete({"delete from ", tableName, " where id = #{id}"})
    int deleteById(String id);

    @Update({"update ",tableName, "set board_default_page_id = #{pageId} where id = #{id}"})
    int setDefaultPage(@Param("id") String id, @Param("pageId") String pageId);

    @Select({"<script>","select id,board_name,board_parent_id,board_level,board_type,board_action,board_index,board_status,board_desc,board_default_page_id,(select page_name from t_brain_page where id = board_default_page_id) board_default_page_name,board_script from",
            tableName, "where board_type = #{boardType}","</script>"})
    List<TBrainBoard> findByBoardType(@Param("boardType") Integer boardType);

    @Select({"select a.id,a.group_id,a.board_id,a.page_id,b.page_name,a.create_user,a.create_time from t_brain_board_setting a left join t_brain_page b on a.page_id = b.id where group_id = #{groupId}"})
    List<TBrainBoardSetting> selectBoardSetting(String groupId);

    @Insert({"insert into ",tableName, "values (#{id},#{boardName},#{boardParentId},#{boardLevel},#{boardType},#{boardAction},#{boardIndex},#{boardStatus},#{boardDesc},#{boardDefaultPageId},#{boardScript},#{createUser},#{createTime})"})
    int add(@Param("id") String id, @Param("boardName") String boardName, @Param("boardParentId") String boardParentId, @Param("boardLevel") Integer boardLevel, @Param("boardType") Integer boardType, @Param("boardAction") Integer boardAction,
             @Param("boardIndex") Integer boardIndex, @Param("boardStatus") Integer boardStatus, @Param("boardDesc") String boardDesc, @Param("boardDefaultPageId") String boardDefaultPageId, @Param("boardScript") String boardScript, @Param("createUser") String createUser, @Param("createTime") Date createTime);
}

