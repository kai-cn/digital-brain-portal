package com.kingroad.brainui.tool.cache.util;

import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

/**
 * 泛型获取工具类
 * @author waltfe
 *
 */
public class GenericsUtils {
	
	/**
	 * 通过反射,获得定义Class时声明的父类的范型参数的类型.
	 * 
	 * @param child 子类对象
	 * @param superClass 父类class
	 * @param typeParamName 泛型名称
	 */
	public static <T> Class<T> getParameterizedType(Object child, Class<?> superClass, String typeParamName) {
		return child == null ? null : getParameterizedType(child.getClass(), superClass, typeParamName);
	}

	/**
	 * 通过反射,获得定义Class时声明的父类的范型参数的类型. 如public BookManager extends GenricManager<Book>
	 * 
	 * @param childClass    子类class
	 * @param superClass    父类class
	 * @param typeParamName 泛型名称
	 */
	@SuppressWarnings("unchecked")
	public static <T> Class<T> getParameterizedType(Class<?> childClass, Class<?> superClass, String typeParamName) {

		if (childClass == null || childClass == Object.class) {
			return null;
		}

		Class<?> topChild = null;
		while ((topChild = findTopChildClass(childClass, superClass)) != null) {

			// 遍历获取泛型名称所在的下标
			int idx = -1;
			TypeVariable<?>[] arrayOfTypeVariable = superClass.getTypeParameters();
			for (int i = 0; i < arrayOfTypeVariable.length; i++) {
				if (typeParamName.equals(arrayOfTypeVariable[i].getName())) {
					idx = i;
					break;
				}
			}

			// 如果对应名称的泛型不存在则直接返回
			if (idx < 0) {
				return null;
			}

			// 获取父类的type对象
			Type genericSuperType = null;
			if (superClass.isInterface()) { // 获取所有实现接口中的superClass的子接口Type对象
				for (Type type : topChild.getGenericInterfaces()) {
					if (tryToClass(type) == superClass) {
						genericSuperType = type;
						break;
					}
				}
			} else { // 获取实现类的Type对象
				genericSuperType = topChild.getGenericSuperclass();
			}

			// 如果type对象不包含泛型参数，则直接返回
			if (!(genericSuperType instanceof ParameterizedType)) {
				return null;
			}

			// 根据找到的下标获取泛型的实际类型
			Type actualTypeParam = ((ParameterizedType) genericSuperType).getActualTypeArguments()[idx];

			// 尝试转换泛型类型并返回结果
			Class<?> result;
			if ((result = tryToClass(actualTypeParam)) != null) {
				return (Class<T>) result;
			}

			// 如果泛型参数的class为泛型变量（<D extends GenericDeclaration>）
			if (actualTypeParam instanceof TypeVariable) {
				TypeVariable<?> v = (TypeVariable<?>) actualTypeParam;

				// 获取泛型的实际声明类型
				GenericDeclaration d = (GenericDeclaration) v.getGenericDeclaration();
				if (d instanceof Class) {
					if ((superClass = (Class<?>) d).isAssignableFrom(childClass)) {
						typeParamName = v.getName();
						continue;
					}
				}

			}

			break;
		}

		return null;
	}

	// 获取最高级子类
	private static Class<?> findTopChildClass(Class<?> child, Class<?> parent) {

		// 如果子类不是接口, 则尝试循环获取parent的最高级子类
		while (!child.isInterface()) {
			Class<?> superclass = child.getSuperclass();
			if (superclass == parent) {
				// 找到并返回parent的最高级子类
				return child;
			} else if (superclass == null) {
				// 如果superclass为null，则说明当child没有父类，退出循环去遍历child实现的interface
				break;
			} else if (!parent.isAssignableFrom(superclass)) {
				// 如果superclass不是parent的实现类，退出循环去遍历child实现的interface
				break;
			}
			child = superclass;
		}

		// 遍历查询child的实现接口
		for (Class<?> interfaze : child.getInterfaces()) {
			if (interfaze == parent) {
				// 找到并返回parent的最高级实现接口
				return child;
			} else if (parent.isAssignableFrom(interfaze)) {
				// 如果当前实现接口是parent的子类, 则递归遍历该接口实现的接口继续查询最高级实现类
				return findTopChildClass(interfaze, parent);
			}
		}

		return null;
	}

	// 尝试转换类型
	private static Class<?> tryToClass(Type type) {
		if (type instanceof ParameterizedType) {
			return (Class<?>)(((ParameterizedType) type).getRawType());
		} else if (type instanceof Class) {
			return (Class<?>) type;
		} else if (type instanceof GenericArrayType) {
			Type componentType = ((GenericArrayType) type).getGenericComponentType();
			if (componentType instanceof ParameterizedType) {
				return (Class<?>)(((ParameterizedType) componentType).getRawType());
			} else if (componentType instanceof Class) {
				return Array.newInstance((Class<?>) componentType, 0).getClass();
			}
		}
		return null;
	}

}