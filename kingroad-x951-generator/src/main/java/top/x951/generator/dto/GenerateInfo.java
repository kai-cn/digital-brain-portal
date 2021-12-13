package top.x951.generator.dto;

import java.util.List;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.Size;

import lombok.Data;

@Data
public class GenerateInfo {

	// 生成包名
	@NotEmpty
	private String packageName;
	
	// 表名数组
	@Size(min = 1)
	private List<String> tableNames;

	// 模板集合
	@Size(min = 1)
	private List<String> moulds;
	
}
