package com.kingroad.brainui.commons;

import cn.hutool.core.bean.BeanUtil;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.utils.JSONArrayImpl;
import com.kingroad.brainui.utils.JSONObjectImpl;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.redis.connection.lettuce.LettuceConnectionFactory;
import org.springframework.data.redis.core.ConvertingCursor;
import org.springframework.data.redis.core.Cursor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ScanOptions;
import org.springframework.data.redis.serializer.RedisSerializer;
import org.springframework.stereotype.Component;
import org.springframework.util.ObjectUtils;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Slf4j
@Component
@SuppressWarnings({ "unchecked", "rawtypes" })
public class CacheUtil {

	@Autowired
	@Qualifier("resisTemplate")
	private RedisTemplate<String, Object> redisTemplate;

	public JSONObject getJsonByHash(String cacheKey) {
		Map<Object, Object> entries = redisTemplate.opsForHash().entries(cacheKey);
		if (entries != null) {
			return new JSONObjectImpl((Map) entries);
		}
		return null;
	}

	public JSONObject getJsonByHashCache(String cacheKey, Object hashKey) {
		Object result = redisTemplate.opsForHash().get(cacheKey, hashKey);
		if (ObjectUtils.isEmpty(result)) {
			return null;
		}
		return getJsonObjectByName(getCacheObjName(result), result);
	}

	private JSONObject getJsonObjectByName(String name, Object obj) {
		switch (name) {
		case "java.util.HashMap":
			return new JSONObjectImpl((Map) obj);
		case "java.util.LinkedHashMap":
			return new JSONObjectImpl((Map) obj);
		case "com.alibaba.fastjson.JSONObject":
			return new JSONObjectImpl((JSONObject) obj);
		default:
			return new JSONObjectImpl(BeanUtil.beanToMap(obj));
		}
	}

	public JSONObject getJsonByListCache(String cacheKey, Integer index) {
		JSONArray jsonArr = getJsonByListCache(cacheKey);
		if (jsonArr != null) {
			try {
				return jsonArr.getJSONObject(index);
			} catch (IndexOutOfBoundsException e) {
				log.warn(index + "位置越界");
			}
		}
		return null;
	}

	/**
	 * 获取值为list的缓存
	 *
	 * @param cacheKey key
	 * @return list
	 */
	public JSONArray getJsonByListCache(String cacheKey) {
		// 取出所有值 0开始，-1结束
		Object result = redisTemplate.opsForList().range(cacheKey, 0, -1);
		if (ObjectUtils.isEmpty(result)) {
			return null;
		}
		String resultClassName = getCacheObjName(result);
		switch (resultClassName) {
		case "java.util.List":
		case "java.util.ArrayList":
			return new JSONArrayImpl((List) result);
		case "com.alibaba.fastjson.JSONArray":
			return new JSONArrayImpl((JSONArray) result);
		}
		return null;
	}

	/**
	 * 统计相似key值个数
	 * redis通配符：
	 * 1、*: 通配任意多个字符
	 * 2、?: 通配单个字符
	 * 3、[]: 通配括号内的某1个字符
	 * @param key 通配key
	 * @return 缓存个数
	 */
	public Long getSize(String key)
	{
		Cursor cursor = null;
		Long l = 0L;
		try {
			ScanOptions options = ScanOptions.scanOptions().count(10000).match(key).build();
			RedisSerializer<String> redisSerializer = (RedisSerializer<String>) redisTemplate.getKeySerializer();
			cursor = (Cursor) redisTemplate.executeWithStickyConnection(redisConnection -> new ConvertingCursor<>(redisConnection.scan(options), redisSerializer::deserialize));
			if(null != cursor)
			{
				while (cursor.hasNext())
				{
					cursor.next();
					l++;
				}
			}
		}catch (Exception e)
		{
			log.error("e", e);
		}finally {
			if(null != cursor)
			{
				try {
					cursor.close();
				} catch (IOException e) {
					throw new RuntimeException(e);
				}
			}
		}

		return l;
	}

	/**
	 * 获取相似key值列表
	 * redis通配符：
	 * 1、*: 通配任意多个字符
	 * 2、?: 通配单个字符
	 * 3、[]: 通配括号内的某1个字符
	 * @param key 通配key
	 * @return 所有匹配的键
	 */
	public List<String> getKeys(String key)
	{
		List<String> list = new ArrayList<>();
		Cursor cursor = null;
		try {
			ScanOptions options = ScanOptions.scanOptions().count(10000).match(key).build();
			RedisSerializer<String> redisSerializer = (RedisSerializer<String>) redisTemplate.getKeySerializer();
			cursor = (Cursor) redisTemplate.executeWithStickyConnection(redisConnection -> new ConvertingCursor<>(redisConnection.scan(options), redisSerializer::deserialize));
			if(null != cursor)
			{
				while (cursor.hasNext())
				{
					String s = cursor.next().toString();
					list.add(s);
				}
			}
		}catch (Exception e)
		{
			log.error("e", e);
		}finally {
			if(null != cursor)
			{
				try {
					cursor.close();
				} catch (IOException e) {
					throw new RuntimeException(e);
				}
			}
		}

		return list;
	}

	private String getCacheObjName(Object obj) {
		String resultClassName = obj.getClass().getName();
		try {
			CacheUtil.class.getClassLoader().loadClass(resultClassName);
		} catch (ClassNotFoundException e) {
			log.warn(resultClassName + "类型转换异常");
		}
		return resultClassName;
	}

	public String getStringByHashCache(String cacheKey, String hashKey) {
		Object object = redisTemplate.opsForHash().get(cacheKey, hashKey);
		if (object != null) {
			return object.toString();
		}
		return null;
	}

	public JSONArray getJsonArrByHashCache(String cacheKey, Object hashKey) {
		Object result = redisTemplate.opsForHash().get(cacheKey, hashKey);
		if (ObjectUtils.isEmpty(result)) {
			return null;
		}
		return getJsonArrayByName(getCacheObjName(result), result);
	}

	private JSONArray getJsonArrayByName(String name, Object obj) {
		switch (name) {
			case "java.util.List":
			case "java.util.ArrayList":
				return new JSONArrayImpl((List) obj);
			case "com.alibaba.fastjson.JSONArray":
				return new JSONArrayImpl((JSONArray) obj);
		}
		return null;
	}

	public int getCountForHashCache(String cacheKey) {
		Map<Object, Object> entries = redisTemplate.opsForHash().entries(cacheKey);
		if (entries != null) {
			return entries.size();
		}
		return 0;
	}

	public boolean hasKeyByHashCache(String cacheKey, String hashKey) {
		return redisTemplate.opsForHash().hasKey(cacheKey, hashKey);
	}

	public void selectDb(int dbIndex) {
		LettuceConnectionFactory jedisConnectionFactory = (LettuceConnectionFactory) redisTemplate
				.getConnectionFactory();
		jedisConnectionFactory.setDatabase(dbIndex);
		redisTemplate.setConnectionFactory(jedisConnectionFactory);
		jedisConnectionFactory.afterPropertiesSet();
	}

}
