package top.x951.generator.dto;

import javax.validation.constraints.NotEmpty;

import lombok.Data;

@Data
public class WebGenerateInfo {
	
	@NotEmpty
	private String groupName;

	@NotEmpty
	private String tag;
	
	private String modelName;
	
}
