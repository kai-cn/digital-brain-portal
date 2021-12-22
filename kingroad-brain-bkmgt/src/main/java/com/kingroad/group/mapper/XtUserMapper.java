package com.kingroad.group.mapper;

import com.kingroad.group.domain.OrgOrg;
import com.kuiren.common.mybatis.mapper.BaseMapper;
import com.kuiren.common.page.Page;
import com.kingroad.group.domain.XtUser;
import org.apache.ibatis.annotations.*;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

/**
 * 用户
 *
 * @author jiaokunpeng
 * @date 2021-11-18 11:35:07
 */

@Mapper
@Component(value = "xtUserMapper")
public interface XtUserMapper extends BaseMapper<XtUser> {

    @Override
    public default Map<String, String> getPropColsMap() {
        return XtUser.Fields.propColsMap;
    }

    String tableName = XtUser.Fields.tableName;
    String PkName = XtUser.Fields.PkName;
    String PkColName = XtUser.Fields.PkColName;

    String whereStrLeft = " <where> a.logic_delete = '0' and (b.group_id is null or b.group_id != #{nowGroupId}) "
            + " <if test='page.meta.groupId != null and page.meta.groupId != \"\"'>and  b.group_id = #{page.meta.groupId} </if>"
            + " <if test='page.meta.orgId != null and page.meta.orgId != \"\"'>and    a.org_id in <foreach collection='orgList' item='e' index='index' open='(' separator = ',' close=')' > #{e.id} </foreach> </if>"
            + " <if test='page.meta.name != null and page.meta.name != \"\"'>and    a.name like concat('%',#{page.meta.name},'%') </if>"
            + " <if test='page.meta.isOutUser != null and page.meta.isOutUser != \"\"'>and    a.is_out_user = #{page.meta.isOutUser} </if>"
            + " </where> ";
    String whereStrRight = "<where> a.logic_delete = '0' and b.group_id = #{nowGroupId} "
            + " <if test='page.meta.groupId != null and page.meta.groupId != \"\"'>and  b.group_id = #{page.meta.groupId} </if>"
            + " <if test='page.meta.orgId != null and page.meta.orgId != \"\"'>and    a.org_id in <foreach collection='orgList' item='e' index='index' open='(' separator = ',' close=')' > #{e.id} </foreach> </if>"
            + " <if test='page.meta.name != null and page.meta.name != \"\"'>and    a.name like concat('%',#{page.meta.name},'%') </if>"
            + " <if test='page.meta.isOutUser != null and page.meta.isOutUser != \"\"'>and    a.is_out_user = #{page.meta.isOutUser} </if>"
            + " </where> ";
    String innerTableNames = " select  a.*, b.*, c.name org_name  from " + tableName + " a "
            + " left join (select t1.user_id,t2.id group_id,t2.group_name from t_brain_user_group t1 left join t_brain_group t2 on t1.group_id = t2.id) b "
            + " on a.id = b.user_id "
            + " left join org_org c "
            + " on a.org_id = c.id ";
    String countTableNames = " select  count(*)  from " + tableName + " a "
            + " left join (select t1.user_id,t2.id group_id,t2.group_name from t_brain_user_group t1 left join t_brain_group t2 on t1.group_id = t2.id) b "
            + " on a.id = b.user_id "
            + " left join org_org c "
            + " on a.org_id = c.id ";
    String pageStr = " <if test='page.orderStr !=null'> order by #{page.orderStr} </if>"
            + " <if test='page.needPage ==true '>  limit #{page.startRow}, #{page.pageSize}  </if> ";


    @Select({"<script> ", innerTableNames, whereStrLeft, pageStr, "</script>"})
    List<XtUser> findPageLeft(@Param("page") Page<XtUser> page, @Param("nowGroupId") String nowGroupId, @Param("orgList") List<OrgOrg> orgList);

    @Select({"<script> ", innerTableNames, whereStrRight, pageStr, "</script>"})
    List<XtUser> findPageRight(@Param("page") Page<XtUser> page, @Param("nowGroupId") String nowGroupId, @Param("orgList") List<OrgOrg> orgList);

    @Select({"<script>", countTableNames, whereStrLeft, "</script>"})
    int countByPageLeft(@Param("page") Page<XtUser> page, @Param("nowGroupId") String nowGroupId, @Param("orgList") List<OrgOrg> orgList);

    @Select({"<script>", countTableNames, whereStrRight, "</script>"})
    int countByPageRight(@Param("page") Page<XtUser> page, @Param("nowGroupId") String nowGroupId, @Param("orgList") List<OrgOrg> orgList);
}

