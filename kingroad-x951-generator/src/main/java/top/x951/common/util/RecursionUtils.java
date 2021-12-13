package top.x951.common.util;

import java.io.Serializable;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 递归工具
 * 
 * @author waltfe
 *
 */
public class RecursionUtils {

	/**
	 * 构建RecursionConverter转换类
	 * @param <T>
	 * @param list
	 * @return
	 */
	public static <T> RecursionConverter<T, T>.IdGetterSupplier build(List<T> list) {
		RecursionConverter<T, T> recursionConverter = new RecursionConverter<T, T>(list, null);
		return recursionConverter.new IdGetterSupplier(recursionConverter);
	}
	
	/**
	 * 构建RecursionConverter转换类
	 * @param <T>
	 * @param <R>
	 * @param list
	 * @param resultClass
	 * @return
	 */
	public static <T, R> RecursionConverter<T, R>.IdGetterSupplier build(List<T> list, Class<R> resultClass) {
		RecursionConverter<T, R> recursionConverter = new RecursionConverter<T, R>(list, resultClass);
		return recursionConverter.new IdGetterSupplier(recursionConverter);
	}

	/**
	 * 递归数据转换类 
	 * @desc 用于将列表结构转换为数据结构
	 * @author waltfe
	 *
	 * @param <T>
	 * @param <R>
	 */
	public static class RecursionConverter<T, R> {

		// 源数据
		private List<T> list;
		// 结果类型
		private Class<R> resultClass;
		// id获取器
		private Function<T, Serializable> idGetter;
		// 父获取器
		private Function<T, Serializable> prarentIdGetter;
		// 子集设置器
		private BiConsumer<R, List<R>> childrenSetter;

		public RecursionConverter(List<T> list, Class<R> resultClass) {
			this.list = list;
			this.resultClass = resultClass;
		}

		// 转换(默认最高级对象的parentId为null)
		public List<R> convert() {
			return convert(null);
		}

		// 转换
		@SuppressWarnings("unchecked")
		public List<R> convert(Serializable parentId) {
			return list.stream().filter(record -> {
				Serializable childParentId = prarentIdGetter.apply(record);
				return childParentId == parentId || (parentId != null && parentId.equals(childParentId));
			}).map(record -> {
				R r = resultClass == null ? (R) record : ReflectBeanUtil.copy(record, resultClass);
				childrenSetter.accept(r, convert(idGetter.apply(record)));
				return r;
			}).collect(Collectors.toList());
		}


		// id提供器
		public class IdGetterSupplier {
			
			private RecursionConverter<T, R> recursionConverter;

			public IdGetterSupplier(RecursionConverter<T, R> recursionConverter) {
				this.recursionConverter = recursionConverter;
			}

			public ParentIdGetterSupplier idGetter(Function<T, Serializable> idGetter) {
				recursionConverter.idGetter = idGetter;
				return new ParentIdGetterSupplier(recursionConverter);
			}

		}

		// parentId提供器
		public class ParentIdGetterSupplier {
			
			private RecursionConverter<T, R> recursionConverter;
			
			public ParentIdGetterSupplier(RecursionConverter<T, R> recursionConverter) {
				this.recursionConverter = recursionConverter;
			}

			public ChildrenSetterSupplier prarentIdGetter(Function<T, Serializable> prarentIdGetter) {
				recursionConverter.prarentIdGetter = prarentIdGetter;
				return new ChildrenSetterSupplier(recursionConverter);
			}

		}

		// children提供器
		public class ChildrenSetterSupplier {
			
			private RecursionConverter<T, R> recursionConverter;
			
			public ChildrenSetterSupplier(RecursionConverter<T, R> recursionConverter) {
				this.recursionConverter = recursionConverter;
			}

			public RecursionConverter<T, R> childrenSetter(BiConsumer<R, List<R>> childrenSetter) {
				recursionConverter.childrenSetter = childrenSetter;
				return recursionConverter;
			}

		}

	}

}
