package top.x951.generator.converter.impl;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Component;

import top.x951.generator.converter.ColumnTypeConverter;

@Component
public class DateConverter extends ColumnTypeConverter {

	@Override
	public List<String> getSupportTypes() {
		return Arrays.asList("date", "time", "year");
	}

	@Override
	public String getJavaTypeName() {
		return "LocalDate";
	}

	@Override
	public String getPackagePath() {
		return "java.time.LocalDate";
	}

}
