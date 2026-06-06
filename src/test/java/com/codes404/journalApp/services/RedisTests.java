package com.codes404.journalApp.services;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.redis.core.RedisTemplate;

@SpringBootTest
public class RedisTests {

    @Autowired
    private RedisTemplate<String, String> redisTemplate;

    @Test
    public void redisTest(){

        // redisTemplate.opsForValue().set("email", "anshukr95086@gmail.com");
        Object obj = redisTemplate.opsForValue().get("name");
        Object obj2 = redisTemplate.opsForValue().get("sal");
        int a = 1;


    }
}
