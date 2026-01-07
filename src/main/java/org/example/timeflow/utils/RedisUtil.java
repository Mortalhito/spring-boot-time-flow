package org.example.timeflow.utils;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;

import java.util.concurrent.TimeUnit;

@Component
public class RedisUtil {

    @Autowired
    private StringRedisTemplate redisTemplate;

    // Token操作
    public void storeToken(String username, String token, long expiration) {
        String key = "token:" + username;
        redisTemplate.opsForValue().set(key, token, expiration, TimeUnit.MILLISECONDS);
    }

    public String getToken(String username) {
        String key = "token:" + username;
        return redisTemplate.opsForValue().get(key);
    }

    public boolean validateToken(String username, String token) {
        String storedToken = getToken(username);
        return token != null && token.equals(storedToken);
    }

    public void deleteToken(String username) {
        String key = "token:" + username;
        redisTemplate.delete(key);
    }

    // 验证码操作
    public void storeVerificationCode(String email, String code) {
        String key = "verification:" + email;
        redisTemplate.opsForValue().set(key, code, 5, TimeUnit.MINUTES);
    }

    public String getVerificationCode(String email) {
        String key = "verification:" + email;
        return redisTemplate.opsForValue().get(key);
    }

    public boolean validateVerificationCode(String email, String code) {
        String storedCode = getVerificationCode(email);
        return code != null && code.equals(storedCode);
    }

    public void deleteVerificationCode(String email) {
        String key = "verification:" + email;
        redisTemplate.delete(key);
    }




}