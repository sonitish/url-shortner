package urlshortner.urlshortner;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

@SpringBootTest
public class RedisTests {

    @Autowired
    RedisTemplate redisTemplate;

    @Test
    void loadRedisValue(){
        Object obj = redisTemplate.opsForValue().get("EMAIL");
        System.out.println("objvalue:= " + obj);

        redisTemplate.opsForValue().set("name", "nitish");
    }
}
