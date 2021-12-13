package com.kingroad.board.mapper;

import com.kingroad.board.domain.TBrainBoardSetting;
import com.kuiren.common.mybatis.mapper.BaseMapper;
import com.kuiren.common.page.Page;
import org.apache.ibatis.annotations.*;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

/**
 * 版块设置表
 *
 * @author xiongleibiao
 * @date 2021-11-14 14:34:08
 */

@Mapper
@Component(value = "tBrainBoardSettingMapper")
public interface TBrainBoardSettingMapper extends BaseMapper<TBrainBoardSetting> {

    public default Map<String, String> getPropColsMap() {
        return TBrainBoardSetting.Fields.propColsMap;
    }

    String tableName = TBrainBoardSetting.Fields.tableName;
    String PkName = TBrainBoardSetting.Fields.PkName;
    String PkColName = TBrainBoardSetting.Fields.PkColName;

    String whereStr = "<where> 1= 1 "
                        + " <if test='page.meta.id != null and page.meta.id != \"\"'>and  a.id = #{page.meta.id}      </if>"
                        + " <if test='page.meta.groupId != null and page.meta.groupId != \"\"'>and    a.group_id like concat('%',#{page.meta.groupId},'%')    </if>"
                        + " <if test='page.meta.boardId != null and page.meta.boardId != \"\"'>and    a.board_id like concat('%',#{page.meta.boardId},'%')    </if>"
                        + " <if test='page.meta.pageId != null and page.meta.pageId != \"\"'>and    a.page_id like concat('%',#{page.meta.pageId},'%')    </if>"
                        + " <if test='page.meta.createUser != null and page.meta.createUser != \"\"'>and    a.create_user like concat('%',#{page.meta.createUser},'%')    </if>"
                        + " <if test='page.meta.createTime != null and page.meta.createTime != \"\"'>and     a.create_time between #{page.meta.createTime} and DATE_ADD(#{page.meta.createTime},INTERVAL 1 DAY)   </if>"
                    + " </where> ";
    String innerTableNames = " select  a.*  from " + tableName + "  a ";
    String countTableNames = " select count(*) from " + tableName + "  a ";
    String pageStr = " <if test='page.orderStr !=null'> order by #{page.orderStr} </if>"
            + " <if test='page.needPage ==true '>  limit #{page.startRow}, #{page.pageSize}  </if> ";

    // 所有的列名
    String allColumnName = " id, group_id, board_id, page_id, create_user, create_time";
    // 实体关联的所有属性名
    String allFieldsNameWithEntity = "#{e.id},#{e.groupId},#{e.boardId},#{e.pageId},#{e.createUser},#{e.createTime}";
    // 所有属性名
    String allFieldsName = " #{id},#{groupId},#{boardId},#{pageId},#{createUser},#{createTime}";
    // 所有列名属性名关联对
    String setColumnFeildsPair = "id = #{id},group_id = #{groupId},board_id = #{boardId},page_id = #{pageId},create_user = #{createUser},create_time = #{createTime}";

    @Select({"<script> ", innerTableNames, whereStr, pageStr, "</script>"})
    @Results({
                        @Result(property = "id", column = "id"),
                        @Result(property = "groupId", column = "group_id"),
                        @Result(property = "boardId", column = "board_id"),
                        @Result(property = "pageId", column = "page_id"),
                        @Result(property = "createUser", column = "create_user"),
                        @Result(property = "createTime", column = "create_time"),
            })
    List<TBrainBoardSetting> findByPage(@Param("page") Page<TBrainBoardSetting> page);

    @Select({"<script>", countTableNames, whereStr, "</script>"})
    int countByPage(@Param("page") Page<TBrainBoardSetting> page);

    @Insert({"<script>",
            "insert into ", tableName, " (" + allColumnName + " ) values ",
            "<foreach collection='eList' item='e' index='index' open='(' separator = '),(' close=')' > ", allFieldsNameWithEntity, "</foreach>",
            "</script>"})
    int insertDataList(@Param("eList") List<TBrainBoardSetting> eList);

    @Update({"update ", tableName, "set " + setColumnFeildsPair, " where id = #{id}"
    })
    int update(TBrainBoardSetting e);

    @Delete({"delete from ", tableName, " where id = #{id}"})
    int deleteById(String id);

    @Select({"<script>",
            "select * from t_brain_board_setting where board_id in ",
            "<foreach collection='ids' item='e' index='index' open='(' separator = ',' close=')' > #{e} </foreach>",
            "</script>"})
    List<TBrainBoardSetting> findByBoardId(@Param("ids") List<String> ids);

    @Select({"select * from ", tableName, "where group_id = #{dto.groupId} and board_id = #{dto.boardId}"})
    List<TBrainBoardSetting> findByGroupIdAndBoardId(@Param("dto") TBrainBoardSetting tBrainBoardSetting);

    @Insert({"insert into ", tableName, "values (#{dto.id},#{dto.groupId},#{dto.boardId},#{dto.pageId},#{dto.createUser},#{dto.createTime})"})
    int add(@Param("dto") TBrainBoardSetting tBrainBoardSetting);

    @Delete({"update ", tableName, "set page_id = #{dto.pageId} where group_id = #{dto.groupId} and board_id = #{dto.boardId}"})
    int updateSetting(@Param("dto") TBrainBoardSetting tBrainBoardSetting);

    @Delete({"delete from ", tableName, "where group_id = #{groupId} and board_id = #{boardId}"})
    int deleteItem(@Param("groupId") String groupId, @Param("boardId") String boardId);
}

