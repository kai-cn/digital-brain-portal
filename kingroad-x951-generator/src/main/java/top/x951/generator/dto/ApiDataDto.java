package top.x951.generator.dto;

import java.util.Arrays;
import java.util.List;

import org.apache.commons.lang3.StringUtils;

import lombok.Data;

@Data
public class ApiDataDto {

	// 访问路径
	private String host;

	// 方法名
	private String name;

	// 描述
	private String summary;

	// 请求方法GET、POST、PUT、DELETE
	private String method;

	// 参数列表
	private List<ApiParam> parameters;

	public String getParamType() {
		return Arrays.asList("get", "delete").contains(method.toLowerCase()) ? "params" : "data";
	}

	@Data
	public static class ApiParam {

		public ApiParam(String name, String desc, String type) {
			super();
			this.name = name;
			this.desc = desc;
			this.type = type;
		}

		// 参数名
		private String name;
		// 参数说明
		private String desc;
		// 参数类型
		private String type;

		public String getType() {
			return StringUtils.isEmpty(type) ? "String" : type;
		}

	}

}
