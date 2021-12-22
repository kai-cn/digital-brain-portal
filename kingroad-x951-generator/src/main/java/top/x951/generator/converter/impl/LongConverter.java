package top.x951.generator.converter.impl;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Component;

import top.x951.generator.converter.ColumnTypeConverter;

@Component
public class LongConverter extends ColumnTypeConverter {

	@Override
	public List<String> getSupportTypes() {
		return Arrays.asList("bigint");
	}

	@Override
	public String getJavaTypeName() {
		return "Long";
	}

	@Override
	public String getPackagePath() {
		return null;
	}

}
