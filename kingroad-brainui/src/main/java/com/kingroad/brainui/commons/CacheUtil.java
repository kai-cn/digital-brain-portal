package com.kingroad.brainui.commons;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.redis.connection.lettuce.LettuceConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;
import org.springframework.util.ObjectUtils;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.utils.JSONArrayImpl;
import com.kingroad.brainui.utils.JSONObjectImpl;

import cn.hutool.core.bean.BeanUtil;
import lombok.extern.slf4j.Slf4j;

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

	public JSONArray getJsonByListCache(String cacheKey) {
		Object result = redisTemplate.opsForList().leftPop(cacheKey);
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
