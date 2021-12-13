package top.x951.generator.dto;

import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Set;

import lombok.Data;
import top.x951.generator.freemarker.CustomTemplateMethod;

/**
 * 模板数据
 * 
 * @author Yan2019
 */
@Data
public class MouldData {
	
	public static final String CREATE_FIELD = "create_by";
	public static final String UPDATE_FIELD = "update_by";

	// 包名
	private String packageName;
	
	// 表名
	private String tableName;
	
	// 表备注
	private String tableComment;
	
	// 列集合
	private List<Column> columnList;
	
	//导入包集合
	private Set<String> packageSet;
	
	//生成时间
	private Date date = new Date();
	
	// 自定义模板方法
	private Map<String, CustomTemplateMethod> fun;
	
	//获取系统名称
	public String getSystemName() {
		int end = packageName.lastIndexOf('.');
		int start = packageName.lastIndexOf('.', end - 1);
		return packageName.substring(start + 1, end).toLowerCase();
	}
	
	// 包路径
	public String getPackagePath() {
		return packageName.replaceAll("\\.", "/");
	}

	// 实体类类名
	public String getEntityClassName() {
		String entityName = "";
		
		String[] split = tableName.toLowerCase().split("_");
		for (String string : split) {
			entityName += Character.toUpperCase(string.charAt(0))
					+ (string.length() > 1 ? string.substring(1) : "");
		}
		
		return entityName;
	}

	// 实体类驼峰名称
	public String getEntityName() {
		return Character.toLowerCase(getEntityClassName().charAt(0)) + getEntityClassName().substring(1);
	}
	
}
