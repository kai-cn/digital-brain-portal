package ${packageName}.pojo.ro;

<#list packageSet as package>
import ${package};
</#list>

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * ${tableComment}数据添加Ro
 * @author Yan <510857289@qq.com>
 * @date ${date?string('yyyy年MM月dd日')}
 * @version X951代码生成器-Java基础模板3.0
 */
@Data
@ApiModel(description = "新增${tableComment}数据Ro")
public class ${entityClassName}InsertRo {
	<#list columnList as column>
	<#if column.fieldName != 'id'>
	
	<#if column.javaType == 'String'>
	@NotEmpty(message = "${column.comment}不能为空")
	</#if>
	<#if column.javaType != 'String'>
	@NotNull(message = "${column.comment}不能为空")
	</#if>
	@ApiModelProperty("${column.comment}")
	private ${column.javaType} ${column.fieldName};
	</#if>
	</#list>
	
}
