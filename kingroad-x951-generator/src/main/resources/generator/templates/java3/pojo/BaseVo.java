package ${packageName}.pojo.vo;

<#list packageSet as package>
import ${package};
</#list>

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * ${tableComment}数据Vo
 * @author Yan <510857289@qq.com>
 * @date ${date?string('yyyy年MM月dd日')}
 * @version X951代码生成器-Java基础模板3.0
 */
@Data
@ApiModel(description = "${tableComment}数据Vo")
public class ${entityClassName}Vo {
	<#list columnList as column>
	
	@ApiModelProperty("${column.comment}")
	private ${column.javaType} ${column.fieldName};
	</#list>
	
}
