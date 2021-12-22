package com.kingroad.brainui.utils;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.function.Function;

import org.springframework.beans.BeanUtils;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageInfo;

/**
 * 通用对象拷贝工具类
 * @type: ReflectBeanUtil
 * @author Yan2020
 * @date：2020年11月16日
 *
 */
public class ReflectBeanUtil {

	/**
	 * 拷贝对象
	 *
	 * @param <T>
	 * @param source
	 * @param target
	 * @return
	 */
	public static <T> T copy(Object source, T target) {
		BeanUtils.copyProperties(source, target);
		return target;
	}

	/**
	 * 拷贝对象
	 *
	 * @param <T>
	 * @param source
	 * @param clazz
	 * @return
	 */
	public static <T> T copy(Object source, Class<T> clazz) {
		return copy(source, BeanUtils.instantiateClass(clazz));
	}

	/**
	 * 拷贝数组
	 *
	 * @param <T>
	 * @param sourceList
	 * @param clazz
	 * @return
	 */
	public static <T> List<T> copyList(List<?> sourceList, Class<T> clazz) {
		List<T> list = new ArrayList<>();
		for (Object source : sourceList) {
			list.add(copy(source, clazz));
		}
		return list;
	}

	/**
	 * 拷贝pageInfo
	 *
	 * @param <T>
	 * @param pageInfo
	 * @param clazz
	 * @return
	 */
	public static <T> PageInfo<T> copyPageInfo(PageInfo<?> pageInfo, Class<T> clazz) {
		// 创建page对象，传入当前页，和每页数量进行初始化（page对象是ArrayList的子类，在ArrayList的基础上添加了分页的信息）
		Page<T> page = new Page<>(pageInfo.getPageNum(), pageInfo.getPageSize());
		// 传入总记录数
		page.setTotal(pageInfo.getTotal());
		// 填入转好的数据
		page.addAll(copyList(pageInfo.getList(), clazz));
		// 通过page对象以及pageInfoE中的导航页码数创建要返回的pageInfo<D>对象
		return new PageInfo<>(page, pageInfo.getNavigatePages());
	}

    public static <T, R> List<R> map(Collection<T> collections, Function<T, R> mapping) {
        if (collections == null || collections.isEmpty()) return Collections.emptyList();
        List<R> result = new ArrayList<>(collections.size());
        for (T t : collections) result.add(mapping.apply(t));
        return result;
    }

    /**
     * 映射 pageInfo
     */
    public static <T, R> PageInfo<R> map(PageInfo<T> pageInfo, Function<T, R> mapping) {
        Page<R> page = new Page<>(pageInfo.getPageNum(), pageInfo.getPageSize());
        page.setTotal(pageInfo.getTotal());
        List<T> list = pageInfo.getList();
        List<R> result;
        if (list == null || list.isEmpty()) {
            result = Collections.emptyList();
        } else {
            result = new ArrayList<>(list.size());
            for (T t : list) result.add(mapping.apply(t));
        }
        page.addAll(result);
        return new PageInfo<>(page, pageInfo.getNavigatePages());
    }

}
