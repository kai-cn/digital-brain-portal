package ${packageName}.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.annotations.Api;
import top.x951.common.base.BaseController;
import ${packageName}.entity.${entityClassName};
import ${packageName}.pojo.ro.${entityClassName}InsertRo;
import ${packageName}.pojo.ro.${entityClassName}QueryRo;
import ${packageName}.pojo.ro.${entityClassName}UpdateRo;
import ${packageName}.pojo.vo.${entityClassName}Vo;


/**
 * ${tableComment}控制层
 * @author Yan <510857289@qq.com>
 * @date ${date?string('yyyy年MM月dd日')}
 * @version X951代码生成器-Java基础模板3.0
 */
@Api(tags = "${tableComment}")
@RestController
@RequestMapping("${systemName}/${entityName}")
public class ${entityClassName}Controller extends BaseController<${entityClassName}, ${entityClassName}InsertRo, ${entityClassName}UpdateRo, ${entityClassName}QueryRo, ${entityClassName}Vo> {

}