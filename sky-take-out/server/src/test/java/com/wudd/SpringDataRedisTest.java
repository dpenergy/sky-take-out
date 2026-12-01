package com.wudd;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.redis.core.HashOperations;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ValueOperations;

import java.util.List;

@SpringBootTest
public class SpringDataRedisTest {
    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    @Test
    void testRedisTemplate() {
        ValueOperations<String, Object> valueOperations = redisTemplate.opsForValue();
        valueOperations.set("name","wudd");
        System.out.println(valueOperations.get("name"));

        HashOperations<String, Object, Object> hashOperations = redisTemplate.opsForHash();
        hashOperations.put("myhash","age",22);
        hashOperations.put("myhash","number",23);
        hashOperations.put("myhash","comment","well");
        List<Object> values = hashOperations.values("myhash");
        System.out.println(values);
    }

    @Test
    void test() {
        System.out.println("test");
    }
}
