package com.kingroad.brainui.config.redis;

import org.jetbrains.annotations.NotNull;
import org.springframework.aop.support.AopUtils;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.beans.factory.support.DefaultListableBeanFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.data.redis.core.Cursor;
import org.springframework.data.redis.core.RedisCallback;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ScanOptions;
import org.springframework.stereotype.Service;
import shz.AccessibleHelp;
import shz.R;
import shz.ToSet;
import shz.p.PRException;
import shz.s.cache.CacheParam;
import shz.s.cache.redis.Jco;
import shz.s.cache.redis.RedisCache;
import shz.s.cache.redis.RedisCacheParam;
import shz.s.cache.redis.RedisCacheable;
import com.kingroad.brainui.utils.CglibProxy;

import java.util.*;
import java.util.concurrent.TimeUnit;

@Service
public class RedisService extends RedisCache implements ApplicationContextAware {
	
    @Autowired
    @Qualifier("resisTemplate")
    RedisTemplate<String, Object> template;

    public final RedisTemplate<String, Object> getTemplate() {
        return template;
    }

    private static final String HASH_NULL_CACHE = "HASH_NULL_CACHE";

    @Override
    protected final boolean isNull(String key) {
        return template.opsForHash().hasKey(HASH_NULL_CACHE, key);
    }

    /**
     * 具体的获取缓存方法
     *
     * @param cacheParam 缓存相关参数
     */
    @Override
    protected final Object get(CacheParam cacheParam) {
        Object response = null;
        switch ((Jco) cacheParam.operate()) {
            case GET:
                response = template.opsForValue().get(cacheParam.key());
                break;
            case HGET:
                response = template.opsForHash().get(cacheParam.key(), ((RedisCacheParam) cacheParam).hashKey());
                break;
            case LRANGE:
                response = template.opsForList().range(cacheParam.key(), 0, -1);
                break;
            case SMEMBERS:
                response = template.opsForSet().members(cacheParam.key());
                break;
            default:
        }
        return response;
    }

    @Override
    protected boolean notMatch(String key) {
        //TODO 使用布隆过滤器防穿透，默认不使用 全匹配
        return false;
    }

    private static final String HASH_POSSIBLE_CACHE = "HASH_POSSIBLE_CACHE";

    @Override
    protected final boolean setPossibleNull(String key) {
        return template.opsForHash().putIfAbsent(HASH_POSSIBLE_CACHE, key, 0);
    }

    @Override
    protected final void setNull(String key) {
        template.opsForHash().put(HASH_NULL_CACHE, key, 0);
    }

    @Override
    protected final void removePossibleNull(String key) {
        template.opsForHash().delete(HASH_POSSIBLE_CACHE, key);
    }

    @Override
    protected final void after(CacheParam cacheParam, Object response) {
        RedisCacheParam rcp = (RedisCacheParam) cacheParam;
        if (responseIsEmpty(response) && isSelect(rcp.operate())) {
            return;
        }
        switch (rcp.operate()) {
            case DEL:
                delByRegex(rcp.regexes());
                return;
            case HDEL:
                template.opsForHash().delete(rcp.key(), rcp.hashKey());
                return;
            case GET:
                setPx(rcp.key(), response, rcp.unit().toMillis(rcp.time()));
                break;
            case HGET:
                template.opsForHash().put(rcp.key(), rcp.hashKey(), response);
                break;
            case LRANGE:
                del(rcp.key());
                template.opsForList().leftPushAll(rcp.key(), response);
                break;
            case SMEMBERS:
                del(rcp.key());
                template.opsForSet().add(rcp.key(), ((Collection<?>) response).parallelStream().toArray(Object[]::new));
                break;
            default:
                break;
        }
    }

    private Set<byte[]> scanKeys(RedisTemplate<String, ?> template, String pattern, int count) {
        return template.execute((RedisCallback<Set<byte[]>>) conn -> {
            Set<byte[]> set = new HashSet<>();
            Cursor<byte[]> cursor = conn.scan(ScanOptions.scanOptions().match(pattern).count(count).build());
            while (cursor.hasNext()) {
                set.add(cursor.next());
            }
            return set.isEmpty() ? Collections.emptySet() : set;
        });
    }

    public final Set<String> scanKeys(String pattern, int count) {
        Set<byte[]> bytes = scanKeys(template, pattern, count);
        return ToSet.explicitCollect(bytes.parallelStream().map(String::new), bytes.size());
    }

    public final Long del(String... keys) {
        return template.delete(Arrays.asList(keys));
    }

    public final Long delByRegex(String... regexes) {
        return del(Arrays.stream(regexes).parallel().filter(R::nonBlank).map(regex -> scanKeys(regex, 10))
                .filter(Objects::nonNull).flatMap(Collection::parallelStream).toArray(String[]::new));
    }

    public final boolean setPx(String key, Object value, long milliseconds) {
        template.opsForValue().set(key, value, milliseconds, TimeUnit.MILLISECONDS);
        return true;
    }

    @Override
    public void setApplicationContext(ApplicationContext context) throws BeansException {
        DefaultListableBeanFactory beanFactory = (DefaultListableBeanFactory) context.getAutowireCapableBeanFactory();
        beanFactory.addBeanPostProcessor(new BeanPostProcessor() {
            @Override
            public Object postProcessBeforeInitialization(@NotNull Object bean, @NotNull String beanName) throws BeansException {
                Class<?> cls = AopUtils.isAopProxy(bean) ? AopUtils.getTargetClass(bean) : bean.getClass();
                if (AccessibleHelp.methods(cls).stream().noneMatch(c -> c.isAnnotationPresent(RedisCacheable.class))) {
                    return bean;
                }
                //使用Cglib代理具有RedisCacheable注解方法的实例
                return CglibProxy.getProxy(bean, p -> execute(p.getMethod(), p.getArgs(), args -> {
                    try {
                        return p.getMethod().invoke(bean, args);
                    } catch (Throwable t) {
                        throw PRException.of(t);
                    }
                }));
            }
        });
    }
}
