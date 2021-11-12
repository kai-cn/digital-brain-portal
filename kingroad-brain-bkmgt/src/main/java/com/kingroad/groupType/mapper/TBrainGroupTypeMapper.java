package com.kingroad.groupType.mapper;

import com.kuiren.common.mybatis.mapper.BaseMapper;
import com.kuiren.common.page.Page;
import com.kingroad.groupType.domain.TBrainGroupType;
import org.apache.ibatis.annotations.*;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

/**
 * 群组类型表
 *
 * @author xiongleibiao
 * @date 2021-11-11 16:18:58
 */

@Mapper
@Component(value = "tBrainGroupTypeMapper")
public interface TBrainGroupTypeMapper extends BaseMapper<TBrainGroupType> {

    public default Map<String, String> getPropColsMap() {
        return TBrainGroupType.Fields.propColsMap;
    }

    String tableName = TBrainGroupType.Fields.tableName;
    String PkName = TBrainGroupType.Fields.PkName;
    String PkColName = TBrainGroupType.Fields.PkColName;

    String whereStr = "<where> 1= 1 "
                        + " <if test='page.meta.id != null and page.meta.id != \"\"'>and  a.id = #{page.meta.id}      </if>"
                        + " <if test='page.meta.typeName != null and page.meta.typeName != \"\"'>and    a.type_name like concat('%',#{page.meta.typeName},'%')    </if>"
                        + " <if test='page.meta.typeIndex != null and page.meta.typeIndex != \"\"'>and  a.type_index = #{page.meta.typeIndex}      </if>"
                        + " <if test='page.meta.typeDesc != null and page.meta.typeDesc != \"\"'>and    a.type_desc like concat('%',#{page.meta.typeDesc},'%')    </if>"
                        + " <if test='page.meta.createUser != null and page.meta.createUser != \"\"'>and    a.create_user like concat('%',#{page.meta.createUser},'%')    </if>"
                        + " <if test='page.meta.createTime != null and page.meta.createTime != \"\"'>and     a.create_time between #{page.meta.createTime} and DATE_ADD(#{page.meta.createTime},INTERVAL 1 DAY)   </if>"
                    + " </where> ";
    String innerTableNames = " select  a.*  from " + tableName + "  a ";
    String countTableNames = " select count(*) from " + tableName + "  a ";
    String pageStr = " <if test='page.orderStr !=null'> order by #{page.orderStr} </if>"
            + " <if test='page.needPage ==true '>  limit #{page.startRow}, #{page.pageSize}  </if> ";

    // 所有的列名
    String allColumnName = " id, type_name, type_index, type_desc, create_user, create_time";
    // 实体关联的所有属性名
    String allFieldsNameWithEntity = "#{e.id},#{e.typeName},#{e.typeIndex},#{e.typeDesc},#{e.createUser},#{e.createTime}";
    // 所有属性名
    String allFieldsName = " #{id},#{typeName},#{typeIndex},#{typeDesc},#{createUser},#{createTime}";
    // 所有列名属性名关联对
    String setColumnFeildsPair = "id = #{id},type_name = #{typeName},type_index = #{typeIndex},type_desc = #{typeDesc},create_user = #{createUser},create_time = #{createTime}";

    @Select({"<script> ", innerTableNames, whereStr, pageStr, "</script>"})
    @Results({
                        @Result(property = "id", column = "id"),
                        @Result(property = "typeName", column = "type_name"),
                        @Result(property = "typeIndex", column = "type_index"),
                        @Result(property = "typeDesc", column = "type_desc"),
                        @Result(property = "createUser", column = "create_user"),
                        @Result(property = "createTime", column = "create_time"),
            })
    List<TBrainGroupType> findByPage(@Param("page") Page<TBrainGroupType> page);

    @Select({"<script>", countTableNames, whereStr, "</script>"})
    int countByPage(@Param("page") Page<TBrainGroupType> page);

    @Insert({"<script>",
            "insert into ", tableName, " (" + allColumnName + " ) values ",
            "<foreach collection='eList' item='e' index='index' open='(' separator = '),(' close=')' > ", allFieldsNameWithEntity, "</foreach>",
            "</script>"})
    int insertDataList(@Param("eList") List<TBrainGroupType> eList);

    @Update({"update ", tableName, "set " + setColumnFeildsPair, " where id = #{id}"
    })
    int update(TBrainGroupType e);

    @Delete({"delete from ", tableName, " where id = #{id}"})
    int deleteById(String id);

}

