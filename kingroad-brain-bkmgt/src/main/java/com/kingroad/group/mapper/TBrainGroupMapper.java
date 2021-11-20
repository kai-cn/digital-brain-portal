package com.kingroad.group.mapper;

import com.kingroad.group.domain.*;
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
@Component(value = "tBrainGroupMapper")
public interface TBrainGroupMapper extends BaseMapper<TBrainGroup> {

    @Override
    public default Map<String, String> getPropColsMap() {
        return TBrainGroup.Fields.propColsMap;
    }

    String tableName = TBrainGroup.Fields.tableName;
    String PkName = TBrainGroup.Fields.PkName;
    String PkColName = TBrainGroup.Fields.PkColName;

    String whereStr = "<where> 1= 1 "
            + " <if test='page.meta.id != null and page.meta.id != \"\"'>and  a.id = #{page.meta.id}      </if>"
            + " <if test='page.meta.groupName != null and page.meta.groupName != \"\"'>and    a.group_name like concat('%',#{page.meta.groupName},'%')    </if>"
            + " <if test='page.meta.groupTypeId != null and page.meta.groupTypeId != \"\"'>and    a.group_type_id = #{page.meta.groupTypeId}         </if>"
            + " <if test='page.meta.groupDesc != null and page.meta.groupDesc != \"\"'>and    a.group_desc like concat('%',#{page.meta.groupDesc},'%')    </if>"
            + " <if test='page.meta.isDefault != null and page.meta.isDefault != \"\"'>and  a.is_default = #{page.meta.isDefault}      </if>"
            + " <if test='page.meta.createUser != null and page.meta.createUser != \"\"'>and    a.create_user like concat('%',#{page.meta.createUser},'%')    </if>"
            + " <if test='page.meta.createTime != null and page.meta.createTime != \"\"'>and     a.create_time between #{page.meta.createTime} and DATE_ADD(#{page.meta.createTime},INTERVAL 1 DAY)   </if>"
            + " </where> ";
    String innerTableNames = " select  a.*  from " + tableName + "  a ";
    String countTableNames = " select count(*) from " + tableName + "  a ";
    String pageStr = " <if test='page.orderStr !=null'> order by #{page.orderStr} </if>"
            + " <if test='page.needPage ==true '>  limit #{page.startRow}, #{page.pageSize}  </if> ";

    // 所有的列名
    String allColumnName = " id, group_name, group_type_id, group_desc, is_default, create_user, create_time";
    // 实体关联的所有属性名
    String allFieldsNameWithEntity = "#{e.id},#{e.groupName},#{e.groupTypeId},#{e.groupDesc},#{e.isDefault},#{e.createUser},#{e.createTime}";
    // 所有属性名
    String allFieldsName = " #{id},#{groupName},#{groupTypeId},#{groupDesc},#{isDefault},#{createUser},#{createTime}";
    // 所有列名属性名关联对
    String setColumnFeildsPair = "id = #{id},group_name = #{groupName},group_type_id = #{groupTypeId},group_desc = #{groupDesc},is_default = #{isDefault},create_user = #{createUser},create_time = #{createTime}";

    @Override
    @Select({"<script> ", innerTableNames, whereStr, pageStr, "</script>"})
    @Results({
            @Result(property = "id", column = "id"),
            @Result(property = "groupName", column = "group_name"),
            @Result(property = "groupTypeId", column = "group_type_id"),
            @Result(property = "groupDesc", column = "group_desc"),
            @Result(property = "isDefault", column = "is_default"),
            @Result(property = "createUser", column = "create_user"),
            @Result(property = "createTime", column = "create_time"),
    })
    List<TBrainGroup> findByPage(@Param("page") Page<TBrainGroup> page);

    @Override
    @Select({"<script>", countTableNames, whereStr, "</script>"})
    int countByPage(@Param("page") Page<TBrainGroup> page);

    @Override
    @Insert({"<script>",
            "insert into ", tableName, " (" + allColumnName + " ) values ",
            "<foreach collection='eList' item='e' index='index' open='(' separator = '),(' close=')' > ", allFieldsNameWithEntity, "</foreach>",
            "</script>"})
    int insertDataList(@Param("eList") List<TBrainGroup> eList);

    @Update({"update ", tableName, "set " + setColumnFeildsPair, " where id = #{id}"
    })
    int update(TBrainGroup e);

    @Delete({"delete from ", tableName, " where id = #{id}"})
    int deleteById(String id);

    @Update({"update ", tableName, "set is_default = '2' where is_default = '1'"})
    int resetDefaultGroup();

    @Update({"update ", tableName, "set is_default = '1' where id = #{id}"})
    int setDefaultGroup(@Param("id") String id);

    @Select({"select * from org_org where org_is_delete = '0' order by org_level_code asc"})
    List<OrgOrg> getAllOrg();

    @Select({"select id, case when is_default = 1 then CONCAT(group_name,'（默认群组）') else group_name end group_name, is_default from", tableName})
    List<TBrainGroup> getAllGroup();

    @Delete({"delete from ", tableName, " where id = #{id}"})
    int deleteGroup(@Param("id") String id);

    @Delete({"delete from t_brain_user_group where group_id = #{id}"})
    int deleteUserGroup(@Param("id") String id);

    @Delete({"delete from t_brain_board_setting where group_id = #{id}"})
    int deleteBoardSetting(@Param("id") String id);

    @Delete({"<script>",
            "delete from t_brain_user_group where user_id in",
            "<foreach collection='delList' item='e' index='index' open='(' separator = ',' close=')' > #{e.userId} </foreach>",
            "</script>"})
    int deleteUserGroupByUserIds(@Param("delList") List<TBrainUserGroup> delList);


    String userGroupFieldsNameWithEntity = "#{e.id},#{e.groupId},#{e.userId},#{e.createUser},#{e.createTime}";
    @Insert({"<script>",
            "insert into t_brain_user_group (id, group_id, user_id, create_user, create_time) values ",
            "<foreach collection='saveList' item='e' index='index' open='(' separator = '),(' close=')' > ", userGroupFieldsNameWithEntity, "</foreach>",
            "</script>"})
    void insertUserGroup(@Param("saveList") List<TBrainUserGroup> saveList);

    @Select({"<script>",
            "select * from t_brain_user_group where group_id = #{nowGroupId} and user_id in",
            "<foreach collection='saveList' item='e' index='index' open='(' separator = ',' close=')' > #{e.userId} </foreach>",
            "</script>"})
    List<TBrainUserGroup> selectUser(@Param("saveList") List<TBrainUserGroup> saveList, @Param("nowGroupId") String nowGroupId);
}

