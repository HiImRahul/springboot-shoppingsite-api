package com.Ecom.ShoppingSite.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;

import java.time.Duration;
import org.springframework.stereotype.Service;

@Service
public class OtpService {

    @Autowired
    private StringRedisTemplate redisTemplate;

    public String generateOtp(String identifier) {
        String otp = String.valueOf((int) ((Math.random() * 900000) + 100000)); // 6 digit

        redisTemplate.opsForValue().set(
                "otp:" + identifier,
                otp,
                Duration.ofMinutes(10)
        );

        return otp;
    }

    public boolean validateOtp(String identifier, String otp) {
        String storedOtp = redisTemplate.opsForValue().get("otp:" + identifier);
        return storedOtp != null && storedOtp.equals(otp);
    }
}
