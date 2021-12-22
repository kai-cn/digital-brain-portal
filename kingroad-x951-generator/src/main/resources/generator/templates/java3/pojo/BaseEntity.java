package ${packageName}.entity;

<#list packageSet as package>
import ${package};
</#list>

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import top.x951.common.base.BaseEntity;

/**
 * ${tableComment}实体类
 * @author Yan <510857289@qq.com>
 * @date ${date?string('yyyy年MM月dd日')}
 * @version X951代码生成器-Java基础模板3.0
 */
@Data
@EqualsAndHashCode(callSuper = false)
@ApiModel(description = "${tableComment}数据")
public class ${entityClassName} extends BaseEntity{
	<#list columnList as column>
	
	<#if column.columnName == 'id' || column.columnName == 'ID'>
	@TableId(type = IdType.ASSIGN_ID)
	</#if>
	@ApiModelProperty("${column.comment}")
	private ${column.javaType} ${column.fieldName};
	</#list>
	
}
