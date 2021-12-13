package top.x951.generator.dto;

import lombok.Data;

@Data
public class Column {

	// 列名
	private String columnName;
	
	// 列类型
	private String columnType;
	
	// java类型
	private String javaType;
	
	// 列备注
	private String comment;
	
	public String getFieldName() {
		String fieldName = "";
		String[] split = columnName.toLowerCase().split("_");
		for (int i = 0; i < split.length; i++) {
			if(i != 0) {
				split[i] = Character.toUpperCase(split[i].charAt(0)) + split[i].substring(1);
			}
			fieldName += split[i];
		}
		return fieldName;
	}

}
