# 使用说明

##### tips: 工具中方法返回的集合类都可以保证不为null，因此不必要做非null判断，直接调用集合类的isEmpty判断



#### 1.集合类的流式收集优化

```
ToList:
	/**
     * 大致确定元素个数时的流收集
     */
    public static <E> List<E> explicitCollect(Stream<E> stream, int initialCapacity, int idx) {
        List<E> list = stream.collect(collector(initialCapacity, idx));
        return list.isEmpty() ? Collections.emptyList() : list;
    }

    public static <E> List<E> explicitCollect(Stream<E> stream, int initialCapacity) {
        return explicitCollect(stream, initialCapacity, 0);
    }

	/**
     * 无法确定元素个数时的流收集
     *
     * @param extra 是否需要添加额外元素
     */
    public static <E> List<E> collect(Stream<E> stream, boolean extra) {
        List<E> list = stream.collect(collector());
        return list.isEmpty()
                ? extra ? new LinkedList<>() : Collections.emptyList()
                : list;
    }

    public static <E> List<E> collect(Stream<E> stream) {
        return collect(stream, false);
    }

    /**
     * 无法确定元素个数时的流收集（需要频繁的进行索引查询时选择此方法收集流）
     *
     * @param extra 申请额外空间
     */
    public static <E> List<E> collectArray(Stream<E> stream, int extra) {
        int size = Math.max(extra, 0);
        List<E> list = stream.collect(collector());
        if (list.isEmpty()) return size == 0 ? Collections.emptyList() : new ArrayList<>(size);
        if (size == 0) return new ArrayList<>(list);
        //转ArrayList 提供更快的索引查询
        List<E> result = new ArrayList<>(size + list.size());
        result.addAll(list);
        return result;
    }

    public static <E> List<E> collectArray(Stream<E> stream) {
        return collectArray(stream, 0);
    }

//调用
ToList.explicitCollect(stream,initialCapacity);
ToList.collect(stream);
//无法确定元素个数时的流收集（需要频繁的进行索引查询时选择此方法收集流）
ToList.collectArray(stream);

```



#### 2.本地缓存的使用

```
类属性缓存:

private static final MAPCache<Class<?>, List<Field>> FIELD_CACHE = new MAPCache<>(128);

/**
* 获取类属性
*
* @param cls       类的class对象
* @param predicate 属性过滤器
* @param limit     限制获取属性个数
*/
public static List<Field> fields(Class<?> cls, Predicate<Field> predicate, int limit) {
        Validator.requireNonAnyNull(cls, predicate);
        List<Field> fields = FIELD_CACHE.get(cls);
        if (fields == null) {
            fields = new LinkedList<>();
            Class<?> cur = cls;
            do {
                Arrays.stream(cur.getDeclaredFields()).map(AccessibleHelp::accessibleField).forEach(fields::add);
                cur = cur.getSuperclass();
            } while (cur != null && cur != Object.class);
            if (fields.isEmpty()) {
                FIELD_CACHE.put(cls, Collections.emptyList());
                return Collections.emptyList();
            }
            FIELD_CACHE.put(cls, new ArrayList<>(fields));
        }
        if (fields.isEmpty()) return Collections.emptyList();
        Stream<Field> stream = fields.stream().filter(predicate);
        return limit > 0 ? ToList.collect(stream.limit(limit)) : ToList.collect(stream);
}
    
public static List<Field> fields(Class<?> cls) {
    //默认不获取静态属性
	return fields(cls, f -> (f.getModifiers() & Modifier.STATIC) == 0, 0);
}
    
//调用
List<Field> fields = AccessibleHelp.fields(cls);
    
```

