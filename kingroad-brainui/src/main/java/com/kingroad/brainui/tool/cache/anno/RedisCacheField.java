package com.kingroad.brainui.tool.cache.anno;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;

/**
 * 
 * @author waltfe
 *
 */
@Documented
@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
public @interface RedisCacheField {

	/**
	 * 字段名称
	 */
	String value() default "";

	/**
	 * 字段类型
	 */
	RedisCacheFieldTypeEnum type() default RedisCacheFieldTypeEnum.FIELD;

}
