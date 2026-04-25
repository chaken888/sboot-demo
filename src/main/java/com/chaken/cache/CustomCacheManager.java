package com.chaken.cache;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;

/**
 * @author he.chen@hand-china.com  2023/7/27 19:29
 */
public class CustomCacheManager {

    private static CustomCacheManager customCacheManager = null;


    private Cache<Object, Object> cache;
    private Map<Object, Long> expirationTimes;

    public static CustomCacheManager getInstance() {
        synchronized (CustomCacheManager.class) {
            if (customCacheManager == null) {
                customCacheManager = new CustomCacheManager();
            }
        }
        return customCacheManager;
    }

    private CustomCacheManager() {
        cache = Caffeine.newBuilder().build();
        expirationTimes = new ConcurrentHashMap<>();
    }

    public void put(Object key, Object value, long expireAfterWrite, TimeUnit timeUnit) {
        cache.put(key, value);
        long expirationTime = System.currentTimeMillis() + timeUnit.toMillis(expireAfterWrite);
        expirationTimes.put(key, expirationTime);
    }

    public Object get(Object key, long expireAfterWrite, TimeUnit timeUnit, Function<Object, Object> mappingFunction) {
        long currentTime = System.currentTimeMillis();
        long expirationTime = expirationTimes.getOrDefault(key, 0L);

        if (expirationTime > 0 && currentTime >= expirationTime) {
            cache.invalidate(key);
            expirationTimes.remove(key);
            return mappingFunction.apply(key);
        }
        Object value = cache.getIfPresent(key);
        if (value == null) {
            value = mappingFunction.apply(key);
            put(key, value, expireAfterWrite, timeUnit);
        }

        return value;
    }

}
