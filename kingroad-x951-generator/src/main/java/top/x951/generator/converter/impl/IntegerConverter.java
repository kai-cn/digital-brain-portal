package top.x951.generator.converter.impl;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Component;

import top.x951.generator.converter.ColumnTypeConverter;

@Component
public class IntegerConverter extends ColumnTypeConverter {

	@Override
	public List<String> getSupportTypes() {
		return Arrays.asList("int", "integer", "mediumint", "smallint", "tinyint");
	}

	@Override
	public String getJavaTypeName() {
		return "Integer";
	}

	@Override
	public String getPackagePath() {
		return null;
	}

}
