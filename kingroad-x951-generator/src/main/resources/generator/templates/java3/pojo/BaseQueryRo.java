package ${packageName}.pojo.ro;

<#list packageSet as package>
import ${package};
</#list>

import top.x951.common.query.QueryCondition;
import top.x951.common.query.QueryCondition.ConditionEnum;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * ${tableComment}数据查询Ro
 * @author Yan <510857289@qq.com>
 * @date ${date?string('yyyy年MM月dd日')}
 * @version X951代码生成器-Java基础模板3.0
 */
@Data
@ApiModel(description = "查询${tableComment}数据Ro")
public class ${entityClassName}QueryRo {
	<#list columnList as column>
	<#if column.fieldName != 'id'>
	
	@ApiModelProperty("${column.comment}")
	@QueryCondition(value = "${column.columnName}", condition = ConditionEnum.LIKE)
	private ${column.javaType} ${column.fieldName};
	</#if>
	</#list>
	
}
