package com.augusta.kranken.hospital.service;

import java.util.concurrent.TimeUnit;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class CacheServiceImpl implements CacheService {

	private RedisTemplate<String, Object> redisTemplate;

	private ObjectMapper objectMapper;

	public CacheServiceImpl(RedisTemplate<String, Object> redisTemplate, ObjectMapper objectMapper) {
		this.redisTemplate = redisTemplate;
		this.objectMapper = objectMapper;
	}

	@Override
	public <T> T get(String key, Class<T> clazz) {
		Object data = redisTemplate.opsForValue().get(key);

		if (data == null)
			return null;

		return objectMapper.convertValue(data, clazz);

	}

	@Override
	public void set(String key, Object value, long ttlSeconds) {
		redisTemplate.opsForValue().set(key, value, ttlSeconds, TimeUnit.SECONDS);
	}

	@Override
	public void delete(String key) {
		redisTemplate.delete(key);
	}
}
