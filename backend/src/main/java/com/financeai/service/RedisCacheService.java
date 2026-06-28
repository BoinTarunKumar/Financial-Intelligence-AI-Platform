package com.financeai.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.Optional;

@Service
@Slf4j
@RequiredArgsConstructor
public class RedisCacheService {

    private final RedisTemplate<String, Object> redisTemplate;

    private static final Duration DEFAULT_TTL = Duration.ofMinutes(30);

    /**
     * Save value with default TTL
     */
    @SuppressWarnings("null")
    public void set(String key, Object value) {

        redisTemplate.opsForValue().set(key, value, DEFAULT_TTL);

        log.debug("Cache set for key={}", key);
    }

    /**
     * Save value with custom TTL
     */
    @SuppressWarnings("null")
    public void set(String key, Object value, Duration ttl) {

        redisTemplate.opsForValue().set(key, value, ttl);

        log.debug("Cache set with TTL for key={}", key);
    }

    /**
     * Get cached value
     */
    @SuppressWarnings({ "null" })
    public Optional<Object> get(String key) {

        Object value = redisTemplate.opsForValue().get(key);

        return Optional.ofNullable(value);
    }

    /**
     * Get cached value with type casting
     */
    @SuppressWarnings({ "unchecked", "null" })
    public <T> Optional<T> get(String key, Class<T> type) {

        Object value = redisTemplate.opsForValue().get(key);

        if (value == null) {
            return Optional.empty();
        }

        try {
            return Optional.of((T) value);
        } catch (ClassCastException e) {
            log.error("Type mismatch for key={}", key);
            return Optional.empty();
        }
    }

    /**
     * Delete cache
     */
    @SuppressWarnings("null")
    public void delete(String key) {

        redisTemplate.delete(key);

        log.debug("Cache deleted for key={}", key);
    }

    /**
     * Check if key exists
     */
    @SuppressWarnings("null")
    public boolean exists(String key) {

        Boolean result = redisTemplate.hasKey(key);

        return Boolean.TRUE.equals(result);
    }

    /**
     * Set expiry for key
     */
    @SuppressWarnings("null")
    public void expire(String key, Duration ttl) {

        redisTemplate.expire(key, ttl);

        log.debug("TTL updated for key={}", key);
    }

    /**
     * Clear all cache (use carefully)
     */
    @SuppressWarnings("null")
    public void clearAll() {

        redisTemplate.getConnectionFactory()
                .getConnection()
                .serverCommands()
                .flushAll();

        log.warn("Redis cache cleared completely");
    }
}