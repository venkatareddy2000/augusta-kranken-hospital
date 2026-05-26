package com.augusta.kranken.hospital.service;

public interface CacheService {

	public <T> T get(String key, Class<T> clazz);

	public void set(String key, Object value, long ttlSeconds);

	public void delete(String key);
}
