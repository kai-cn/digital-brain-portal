package ${packageName}.service;

import top.x951.common.base.BaseService;
import ${packageName}.entity.${entityClassName};
import ${packageName}.pojo.ro.${entityClassName}InsertRo;
import ${packageName}.pojo.ro.${entityClassName}QueryRo;
import ${packageName}.pojo.ro.${entityClassName}UpdateRo;
import ${packageName}.pojo.vo.${entityClassName}Vo;

/**
 * ${tableComment}服务层接口
 * @author Yan <510857289@qq.com>
 * @date ${date?string('yyyy年MM月dd日')}
 * @version X951代码生成器-Java基础模板3.0
 */
public interface I${entityClassName}Service extends BaseService<${entityClassName}, ${entityClassName}InsertRo, ${entityClassName}UpdateRo, ${entityClassName}QueryRo, ${entityClassName}Vo> {

}
