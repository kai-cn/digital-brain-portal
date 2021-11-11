package com.kingroad.test.mapper;

import com.kingroad.test.domain.Empower;
import com.kuiren.common.mybatis.mapper.BaseMapper;
import com.kuiren.common.page.Page;
import org.apache.ibatis.annotations.*;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

/**
 * 用户组
 *
 * @author wuxw
 * @date 2021-11-11 09:39:38
 */

@Mapper
@Component(value = "empowerMapper")
public interface EmpowerMapper extends BaseMapper<Empower> {

    public default Map<String, String> getPropColsMap() {
        return Empower.Fields.propColsMap;
    }

    String tableName = Empower.Fields.tableName;
    String PkName = Empower.Fields.PkName;
    String PkColName = Empower.Fields.PkColName;

    String whereStr = "<where> 1= 1 "
                        + " <if test='page.meta.id != null and page.meta.id != \"\"'>and  a.id = #{page.meta.id}      </if>"
                        + " <if test='page.meta.name != null and page.meta.name != \"\"'>and    a.name like concat('%',#{page.meta.name},'%')    </if>"
                        + " <if test='page.meta.descrption != null and page.meta.descrption != \"\"'>and    a.descrption like concat('%',#{page.meta.descrption},'%')    </if>"
                        + " <if test='page.meta.createTime != null and page.meta.createTime != \"\"'>and     a.create_time between #{page.meta.createTime} and DATE_ADD(#{page.meta.createTime},INTERVAL 1 DAY)   </if>"
                        + " <if test='page.meta.createUser != null and page.meta.createUser != \"\"'>and    a.create_user like concat('%',#{page.meta.createUser},'%')    </if>"
                    + " </where> ";
    String innerTableNames = " select  a.*  from " + tableName + "  a ";
    String countTableNames = " select count(*) from " + tableName + "  a ";
    String pageStr = " <if test='page.orderStr !=null'> order by #{page.orderStr} </if>"
            + " <if test='page.needPage ==true '>  limit #{page.startRow}, #{page.pageSize}  </if> ";

    // 所有的列名
    String allColumnName = " id, name, descrption, create_time, create_user";
    // 实体关联的所有属性名
    String allFieldsNameWithEntity = "#{e.id},#{e.name},#{e.descrption},#{e.createTime},#{e.createUser}";
    // 所有属性名
    String allFieldsName = " #{id},#{name},#{descrption},#{createTime},#{createUser}";
    // 所有列名属性名关联对
    String setColumnFeildsPair = "id = #{id},name = #{name},descrption = #{descrption},create_time = #{createTime},create_user = #{createUser}";

    @Select({"<script> ", innerTableNames, whereStr, pageStr, "</script>"})
    @Results({
                        @Result(property = "id", column = "id"),
                        @Result(property = "name", column = "name"),
                        @Result(property = "descrption", column = "descrption"),
                        @Result(property = "createTime", column = "create_time"),
                        @Result(property = "createUser", column = "create_user"),
            })
    List<Empower> findByPage(@Param("page") Page<Empower> page);

    @Select({"<script>", countTableNames, whereStr, "</script>"})
    int countByPage(@Param("page") Page<Empower> page);

    @Insert({"<script>",
            "insert into ", tableName, " (" + allColumnName + " ) values ",
            "<foreach collection='eList' item='e' index='index' open='(' separator = '),(' close=')' > ", allFieldsNameWithEntity, "</foreach>",
            "</script>"})
    int insertDataList(@Param("eList") List<Empower> eList);

    @Update({"update ", tableName, "set " + setColumnFeildsPair, " where id = #{id}"
    })
    int update(Empower e);

    @Delete({"delete from ", tableName, " where id = #{id}"})
    int deleteById(String id);

}

