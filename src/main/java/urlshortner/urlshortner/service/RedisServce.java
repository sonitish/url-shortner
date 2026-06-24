package urlshortner.urlshortner.service;

import org.springframework.data.redis.core.RedisTemplate;
import tools.jackson.databind.ObjectMapper;

public class RedisServce {

    RedisTemplate redisTemplate;

    public <T> T getDataFromRedis(String key, Class<T> entityClass){
        Object o = redisTemplate.opsForValue().get(key);
        ObjectMapper objectMapper = new ObjectMapper();
        return objectMapper.readValue(o.toString(),entityClass);
    }
}
