package ${packageName}.service.impl;

import org.springframework.stereotype.Service;

import top.x951.common.base.BaseServiceImpl;
import ${packageName}.entity.${entityClassName};
import ${packageName}.mapper.${entityClassName}Mapper;
import ${packageName}.service.I${entityClassName}Service;
import ${packageName}.pojo.ro.${entityClassName}InsertRo;
import ${packageName}.pojo.ro.${entityClassName}QueryRo;
import ${packageName}.pojo.ro.${entityClassName}UpdateRo;
import ${packageName}.pojo.vo.${entityClassName}Vo;

/**
 * ${tableComment}服务层
 * @author Yan <510857289@qq.com>
 * @date ${date?string('yyyy年MM月dd日')}
 * @version X951代码生成器-Java基础模板3.0
 */
@Service
public class ${entityClassName}ServiceImpl extends BaseServiceImpl<${entityClassName}Mapper, ${entityClassName}, ${entityClassName}InsertRo, ${entityClassName}UpdateRo, ${entityClassName}QueryRo, ${entityClassName}Vo> implements I${entityClassName}Service{

}
