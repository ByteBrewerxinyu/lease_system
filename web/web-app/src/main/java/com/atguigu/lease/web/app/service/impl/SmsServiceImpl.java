package com.atguigu.lease.web.app.service.impl;

import com.atguigu.lease.common.constant.RedisConstant;
import com.atguigu.lease.web.app.service.SmsService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Slf4j
@Service
public class SmsServiceImpl implements SmsService {

    @Autowired
    private StringRedisTemplate redisTemplate;

    /**
     * 发送短信功能（开发测试版）。
     * 只提供手机号码和验证码，将验证码存入 Redis，并在控制台打印，不实际发送短信。
     * 适用于开发测试环境，避免产生费用。
     * 
     * @param phone 手机号码
     * @param code  验证码
     */
    @Override
    public void sendCode(String phone, String code) {
        // 1. 将验证码存入 Redis，5 分钟过期
        String key = RedisConstant.APP_LOGIN_PREFIX + phone;
        redisTemplate.opsForValue().set(key, code, RedisConstant.APP_LOGIN_CODE_TTL_SEC, TimeUnit.SECONDS);
        
        // 2. 在控制台打印验证码，方便开发测试查看
        log.info("【短信验证码】手机号：{}, 验证码：{}", phone, code);
        System.out.println("===========================================");
        System.out.println("【短信验证码】手机号：" + phone);
        System.out.println("【短信验证码】验证码：" + code);
        System.out.println("===========================================");
    }
}
