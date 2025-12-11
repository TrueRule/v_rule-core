package com.vgbhfive.v_rule.core.common.utils;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/**
 * @projectName: v_rule-core
 * @author: vgbhfive
 * @date: 2025/12/6 21:33
 */
@Component
public class RedisUtil {

    private static final Logger logger = LoggerFactory.getLogger(RedisUtil.class);

    @Autowired
    private RedisTemplate<String, String> redisTemplate;

    public Integer incrementAndExpire(String type) {
        Long id = redisTemplate.opsForValue().increment(type, 1);
        redisTemplate.expire(type, 1, TimeUnit.DAYS);
        return id.intValue();
    }

    public void set(String key, String value) {
        redisTemplate.opsForValue().set(key, value);
    }

    public void multiSet(Map<String, String> kv) {
        redisTemplate.opsForValue().multiSet(kv);
    }

    public List<String> multiGet(List<String> keys) {
        return redisTemplate.opsForValue().multiGet(keys);
    }

    public String get(String key) {
        return redisTemplate.opsForValue().get(key);
    }

}
