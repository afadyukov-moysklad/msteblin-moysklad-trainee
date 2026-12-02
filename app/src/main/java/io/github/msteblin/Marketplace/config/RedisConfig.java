package io.github.msteblin.Marketplace.config;

import io.github.msteblin.Marketplace.idempotency.CartGoodIdempotency;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.JacksonJsonRedisSerializer;
import org.springframework.data.redis.serializer.RedisSerializer;
import tools.jackson.databind.ObjectMapper;

@Configuration
@SuppressWarnings("unused")
public class RedisConfig {
    @Bean
    public RedisTemplate<String, CartGoodIdempotency> cartGoodIdempotencyRedisTemplate(
            RedisConnectionFactory connectionFactory,
            ObjectMapper objectMapper
    ) {
        RedisTemplate<String, CartGoodIdempotency> template = new RedisTemplate<>();
        template.setConnectionFactory(connectionFactory);
        template.setKeySerializer(RedisSerializer.string());
        template.setValueSerializer(new JacksonJsonRedisSerializer<>(objectMapper, CartGoodIdempotency.class));
        return template;
    }
}
