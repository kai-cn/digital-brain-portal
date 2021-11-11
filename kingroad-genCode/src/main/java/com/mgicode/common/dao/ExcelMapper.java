package com.mgicode.common.dao;

import com.mgicode.common.domain.ExcelDO;
import com.mgicode.common.domain.ListTemplate;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

public interface ExcelMapper {


	@Select("select * from project_template where name = #{name} and num = #{num} and parent_id=#{parentId} limit 1")
    ExcelDO get(@Param("name") String name, @Param("num") String num, @Param("parentId") String parentId);


	@Insert(" insert into project_template (id,epid,parent_id,name,num,source_type,sort,is_delete,create_at,create_by)"
			+ "  value(#{excelDO.id},#{excelDO.epid},#{excelDO.parentId},#{excelDO.name}" +
			",#{excelDO.num},#{excelDO.sourceType},#{excelDO.sort},#{excelDO.isDelete},#{excelDO.createAt},#{excelDO.createBy})")
	int insert(@Param("excelDO") ExcelDO excelDO);


	@Select("select * from meterage_list_template where subitem_code = #{subitemCode} limit 1")
    ListTemplate getListTemplate(@Param("subitemCode") String subitemCode);

	@Insert(" insert into meterage_list_template (id, version_id, parent_id, subitem_code, subitem_name, " +
			" description, meterage_unit, project_content, create_time," +
			" tree_code, chapter_type, sort)"
			+ "  value(#{listTemplate.id},#{listTemplate.versionId},#{listTemplate.parentId},#{listTemplate.subitemCode}" +
			",#{listTemplate.subitemName},#{listTemplate.description},#{listTemplate.meterageUnit},#{listTemplate.projectContent}" +
			",#{listTemplate.createTime},#{listTemplate.treeCode},#{listTemplate.chapterType},#{listTemplate.sort})")
	int insertListTemplate(@Param("listTemplate") ListTemplate listTemplate);

	@Update(" update meterage_list_template set description=#{listTemplate.description}" +
			",  project_content=#{listTemplate.projectContent} " +
			" where id=#{listTemplate.id}")
	int updateListTemplate(@Param("listTemplate") ListTemplate listTemplate);
}
