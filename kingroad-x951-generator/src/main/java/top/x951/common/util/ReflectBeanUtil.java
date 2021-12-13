package top.x951.common.util;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;

import org.springframework.beans.BeanUtils;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageInfo;

/**
 * 通用对象拷贝工具类
 * 
 * @type: ReflectBeanUtil
 * @author Yan2020 @date：2020年11月16日
 *
 */
public class ReflectBeanUtil {

	/**
	 * 拷贝对象
	 */
	public static <T> T copy(Object source, T target) {
		if(source == null){
			return null;
		}
		BeanUtils.copyProperties(source, target);
		return target;
	}

	/**
	 * 拷贝对象
	 */
	public static <T> T copy(Object source, Class<T> clazz) {
		if(source == null){
			return null;
		}
		return copy(source, BeanUtils.instantiateClass(clazz));
	}

	/**
	 * 拷贝对象
	 */
	public static <T> T copy(Object source, Supplier<T> supplier) {
		if(source == null){
			return null;
		}
		return copy(source, supplier.get());
	}

	/**
	 * 拷贝集合l
	 */
	public static <T> List<T> copyList(List<?> sourceList, Class<T> clazz) {
		List<T> list = new ArrayList<>(sourceList.size());
		for (Object source : sourceList) {
			list.add(copy(source, clazz));
		}
		return list;
	}

	/**
	 * 拷贝集合
	 */
	public static <T> List<T> copyList(List<?> sourceList, Supplier<T> supplier) {
		List<T> list = new ArrayList<>(sourceList.size());
		for (Object source : sourceList) {
			list.add(copy(source, supplier.get()));
		}
		return list;
	}

	/**
	 * 拷贝pageInfo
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

	/**
	 * 拷贝pageInfo
	 */
	public static <T> PageInfo<T> copyPageInfo(PageInfo<?> pageInfo, Supplier<T> supplier) {
		// 创建page对象，传入当前页，和每页数量进行初始化（page对象是ArrayList的子类，在ArrayList的基础上添加了分页的信息）
		Page<T> page = new Page<>(pageInfo.getPageNum(), pageInfo.getPageSize());
		// 传入总记录数
		page.setTotal(pageInfo.getTotal());
		// 填入转好的数据
		page.addAll(copyList(pageInfo.getList(), supplier));
		// 通过page对象以及pageInfoE中的导航页码数创建要返回的pageInfo<D>对象
		return new PageInfo<>(page, pageInfo.getNavigatePages());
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
