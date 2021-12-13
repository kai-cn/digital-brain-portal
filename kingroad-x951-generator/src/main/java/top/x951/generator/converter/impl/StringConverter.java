package top.x951.generator.converter.impl;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Component;

import top.x951.generator.converter.ColumnTypeConverter;

@Component
public class StringConverter extends ColumnTypeConverter {

	@Override
	public List<String> getSupportTypes() {
		return Arrays.asList("enum", "blob", "longblob", "mediumblob", "tinyblob", "text", "mediumtext", "longtext", "tinytext", "varchar", "char");
	}

	@Override
	public String getJavaTypeName() {
		return "String";
	}

	@Override
	public String getPackagePath() {
		return null;
	}

}
