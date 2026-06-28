package com.financeai.cache;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class RedisService {

    private final RedisTemplate<String, Object> redisTemplate;

    /**
     * Default cache TTL (30 minutes)
     */
    private static final Duration DEFAULT_TTL = Duration.ofMinutes(30);

    /**
     * Store object in Redis using default TTL.
     */
    @SuppressWarnings("null")
    public void save(String key, Object value) {

        redisTemplate.opsForValue()
                .set(key, value, DEFAULT_TTL);

    }

    /**
     * Store object with custom TTL.
     */
    @SuppressWarnings("null")
    public void save(String key,
                     Object value,
                     Duration ttl) {

        redisTemplate.opsForValue()
                .set(key, value, ttl);

    }

    /**
     * Retrieve object from Redis.
     */
    @SuppressWarnings("null")
    public Optional<Object> get(String key) {

        return Optional.ofNullable(
                redisTemplate.opsForValue().get(key)
        );

    }

    /**
     * Retrieve object with type.
     */
    @SuppressWarnings({ "unchecked", "null" })
    public <T> Optional<T> get(String key,
                               Class<T> type) {

        Object value = redisTemplate.opsForValue().get(key);

        if (type.isInstance(value)) {
            return Optional.of((T) value);
        }

        return Optional.empty();

    }

    /**
     * Check if key exists.
     */
    @SuppressWarnings("null")
    public boolean exists(String key) {

        Boolean exists = redisTemplate.hasKey(key);

        return Boolean.TRUE.equals(exists);

    }

    /**
     * Delete cache entry.
     */
    @SuppressWarnings("null")
    public void delete(String key) {

        redisTemplate.delete(key);

    }

    /**
     * Update cache.
     */
    public void update(String key,
                       Object value) {

        save(key, value);

    }

    /**
     * Get remaining TTL.
     */
    @SuppressWarnings("null")
    public Duration getTTL(String key) {

        Long seconds = redisTemplate.getExpire(key);

        if (seconds == null || seconds < 0) {
            return Duration.ZERO;
        }

        return Duration.ofSeconds(seconds);

    }

    /**
     * Extend cache expiration.
     */
    @SuppressWarnings("null")
    public void expire(String key,
                       Duration ttl) {

        redisTemplate.expire(key, ttl);

    }

    /**
     * Clear all cached entries.
     * Use with caution.
     */
    @SuppressWarnings("null")
    public void clearAll() {

        redisTemplate.getConnectionFactory()
                .getConnection()
                .serverCommands()
                .flushAll();

    }

}