package top.x951.generator.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import top.x951.generator.dto.Column;

/**
 * 生成器数据访问层
 * @author waltfe
 *
 */
public interface X951GeneratorMapper {

	@Select("select database()")
	public String getTableSchema();

	@Select("show tables")
	public List<String> getTableList();

	@Select("select t.column_name,t.column_comment as comment,t.data_type as column_type from information_schema.`columns` t "
			+ "where t.table_schema = #{tableSchema} and t.table_name = #{tableName} order by t.ordinal_position")
	public List<Column> getColumList(@Param("tableSchema") String tableSchema, @Param("tableName") String tableName);

	@Select("select t.table_comment from information_schema.`tables` t where t.table_schema = #{tableSchema} and table_name = #{tableName}")
	public String getTableComment(@Param("tableSchema") String tableSchema, @Param("tableName") String tableName);

}
