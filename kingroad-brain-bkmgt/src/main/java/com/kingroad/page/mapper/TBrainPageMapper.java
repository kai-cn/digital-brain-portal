package com.kingroad.page.mapper;

import com.kingroad.board.domain.TBrainBoard;
import com.kingroad.board.domain.TBrainBoardSetting;
import com.kuiren.common.mybatis.mapper.BaseMapper;
import com.kuiren.common.page.Page;
import com.kingroad.page.domain.TBrainPage;
import org.apache.ibatis.annotations.*;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * 页面管理表
 *
 * @author xiongxinghai
 * @date 2021-11-12 17:03:56
 */

@Mapper
@Component(value = "tBrainPageMapper")
public interface TBrainPageMapper extends BaseMapper<TBrainPage> {

    public default Map<String, String> getPropColsMap() {
        return TBrainPage.Fields.propColsMap;
    }

    String tableName = TBrainPage.Fields.tableName;
    String PkName = TBrainPage.Fields.PkName;
    String PkColName = TBrainPage.Fields.PkColName;

    String whereStr = "<where> 1= 1 "
            + " <if test='page.meta.id != null and page.meta.id != \"\"'>and  a.id = #{page.meta.id}      </if>"
            + " <if test='page.meta.pageName != null and page.meta.pageName != \"\"'>and    a.page_name like concat('%',#{page.meta.pageName},'%')    </if>"
            + " <if test='page.meta.pageType != null and page.meta.pageType != \"\"'>and  a.page_type = #{page.meta.pageType}      </if>"
            + " <if test='page.meta.pageAction != null and page.meta.pageAction != \"\"'>and    a.page_action like concat('%',#{page.meta.pageAction},'%')    </if>"
            + " <if test='page.meta.pageImage != null and page.meta.pageImage != \"\"'>and    a.page_image like concat('%',#{page.meta.pageImage},'%')    </if>"
            + " <if test='page.meta.pageDesc != null and page.meta.pageDesc != \"\"'>and    a.page_desc like concat('%',#{page.meta.pageDesc},'%')    </if>"
            + " <if test='page.meta.pageScript != null and page.meta.pageScript != \"\"'>and    a.page_script like concat('%',#{page.meta.pageScript},'%')    </if>"
            + " <if test='page.meta.boardId != null and page.meta.boardId != \"\"'>and    a.board_id = #{page.meta.boardId}   </if>"
            + " <if test='page.meta.boardName != null and page.meta.boardName != \"\"'>and  b.boardName = #{page.meta.boardName}      </if>"
            + " <if test='page.meta.createUser != null and page.meta.createUser != \"\"'>and    a.create_user like concat('%',#{page.meta.createUser},'%')    </if>"
            + " <if test='page.meta.createTime != null and page.meta.createTime != \"\"'>and     a.create_time between #{page.meta.createTime} and DATE_ADD(#{page.meta.createTime},INTERVAL 1 DAY)   </if>"
            + " </where> ";
    // String innerTableNames = " select  a.*  ,  b.board_name  from " + tableName + " a join t_brain_board b on a.board_id = b.id ";
    String innerTableNames = " select  a.*  ,  b.board_name  from " + tableName + " a left join t_brain_board b  on a.board_id = b.id";
    String countTableNames = " select count(*) from " + tableName + "  a ";
    String pageStr = " <if test='page.orderStr !=null'> order by #{page.orderStr} </if>"
            + " <if test='page.needPage ==true '>  limit #{page.startRow}, #{page.pageSize}  </if> ";

    // 所有的列名
    String allColumnName = " id, page_name, page_type, page_action, page_image, page_desc, page_script, board_id, create_user, create_time";
    // 实体关联的所有属性名
    String allFieldsNameWithEntity = "#{e.id},#{e.pageName},#{e.pageType},#{e.pageAction},#{e.pageImage},#{e.pageDesc},#{e.pageScript},#{e.boardId},#{e.createUser},#{e.createTime}";
    // 所有属性名
    String allFieldsName = " #{id},#{pageName},#{pageType},#{pageAction},#{pageImage},#{pageDesc},#{pageScript},#{boardId},#{createUser},#{createTime}";
    // 所有列名属性名关联对
    String setColumnFeildsPair = "id = #{id},page_name = #{pageName},page_type = #{pageType},page_action = #{pageAction},page_image = #{pageImage},page_desc = #{pageDesc},page_script = #{pageScript},board_id = #{boardId},create_user = #{createUser},create_time = #{createTime}";

    @Select({"<script> ", innerTableNames, whereStr, pageStr, "</script>"})
    @Results({
            @Result(property = "id", column = "id"),
            @Result(property = "pageName", column = "page_name"),
            @Result(property = "pageType", column = "page_type"),
            @Result(property = "pageAction", column = "page_action"),
            @Result(property = "pageImage", column = "page_image"),
            @Result(property = "pageDesc", column = "page_desc"),
            @Result(property = "pageScript", column = "page_script"),
            @Result(property = "boardId", column = "board_id"),
            @Result(property = "boardName", column = "board_name"),
            @Result(property = "createUser", column = "create_user"),
            @Result(property = "createTime", column = "create_time"),
    })
    List<TBrainPage> findByPage(@Param("page") Page<TBrainPage> page);

    @Select({"<script>", countTableNames, whereStr, "</script>"})
    int countByPage(@Param("page") Page<TBrainPage> page);

    @Insert({"<script>",
            "insert into ", tableName, " (" + allColumnName + " ) values ",
            "<foreach collection='eList' item='e' index='index' open='(' separator = '),(' close=')' > ", allFieldsNameWithEntity, "</foreach>",
            "</script>"})
    int insertDataList(@Param("eList") List<TBrainPage> eList);

    @Update({"update ", tableName, "set " + setColumnFeildsPair, " where id = #{id}"
    })
    int update(TBrainPage e);

    @Delete({"delete from ", tableName, " where id = #{id}"})
    int deleteById(String id);

    @Select({"select * from ", tableName, " where page_name = #{pageName}"})
    List<TBrainPage> findByPageName(String pageName);

    @Select({"select * from ", tableName, " where board_id = #{boardId}"})
    List<TBrainPage> findPagesByBoardId(String boardId);

    @Select({"select * from ", tableName})
    List<TBrainPage> findAll();

    @Select({"select * from ", tableName, " where board_id = #{boardId} ,page_name=#{pageName}"})
    TBrainPage selectByPageNameAndBoardId(String pageName, String boardId);

    @Select({"select * from ", tableName, " where id=#{id}"})
    TBrainPage findById(String pageId);

    @Select({"select * from ", TBrainBoardSetting.Fields.tableName, " where page_id=#{pageId}"})
    List<TBrainBoardSetting> findTBrainBoardSettingById(String pageId);

    @Update({"update ", tableName, " set board_id = '' where board_id = #{boardId}"})
    int updateBoardId(String boardId);

    @Delete({"delete from ", TBrainBoardSetting.Fields.tableName, " where page_id=#{pageId}"})
    void deleteTBrainBoardSetting(String pageId);


    @Insert({"insert into ", tableName, " (id,page_name,page_type,page_action,page_image,page_desc,page_script,board_id,create_user,create_time) " +
            "values (#{id},#{pageName},#{pageType},#{pageAction},#{pageImage},#{pageDesc},#{pageScript},#{boardId},#{createUser},#{createTime})"})
    int saveNew(String id, String pageName, Integer pageType, String pageAction, String pageImage, String pageDesc, String pageScript, String boardId, String createUser, Date createTime);

    @Delete({"delete from ", tableName, " where id=#{pageId}"})
    void deletePage(String pageId);

    @Update({"update ", TBrainBoard.Fields.tableName, " set board_default_page_id = null where board_default_page_id = #{pageId}"})
    void deleteDefualtePage(String pageId);

    @Select({"select * from ", TBrainBoard.Fields.tableName, " where id=#{boarIdOld}"})
    TBrainBoard selectBoard(String boarIdOld);
}

