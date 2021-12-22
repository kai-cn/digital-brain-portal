package top.x951.generator.dto;

import io.swagger.models.Operation;
import lombok.Data;

/**
 * 方法数据
 * 
 * @author waltfe
 *
 */
@Data
public class MethodDto {

	public MethodDto(String path, String type, Operation operation, Integer order) {
		this.path = path.replace("{", "${params.");
		this.type = type;
		this.operation = operation;
		this.order = order;
	}

	// 访问路径
	private String path;
	
	// 方法类型(get、post、put、delete)
	private String type;
	
	// 方法信息对象
	private Operation operation;
	
	// 排序
	private Integer order;

}