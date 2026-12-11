package com.itheima.consultant.config;

import dev.langchain4j.community.store.embedding.redis.RedisEmbeddingStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RedisEmbeddingStoreConfig {

    @Value("${spring.data.redis.host:localhost}")
    private String host;

    @Value("${spring.data.redis.port:6379}")
    private int port;

    //显式指定向量维度(1024), 自定义Bean会使starter自动配置退让, 避免启动时调embedding接口探测维度
    @Bean
    public RedisEmbeddingStore redisEmbeddingStore() {
        return RedisEmbeddingStore.builder()
                .host(host)
                .port(port)
                .dimension(1024)
                .build();
    }
}
