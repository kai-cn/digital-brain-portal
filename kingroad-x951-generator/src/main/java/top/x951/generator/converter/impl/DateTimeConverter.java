package top.x951.generator.converter.impl;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Component;

import top.x951.generator.converter.ColumnTypeConverter;

@Component
public class DateTimeConverter extends ColumnTypeConverter {

	@Override
	public List<String> getSupportTypes() {
		return Arrays.asList("timestamp", "datetime");
	}

	@Override
	public String getJavaTypeName() {
		return "LocalDateTime";
	}

	@Override
	public String getPackagePath() {
		return "java.time.LocalDateTime";
	}

}
