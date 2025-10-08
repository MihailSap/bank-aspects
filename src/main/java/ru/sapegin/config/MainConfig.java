package ru.sapegin.config;

import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import ru.sapegin.aspect.CachedAspect;
import ru.sapegin.util.CacheStorage;

@Configuration
@EnableAspectJAutoProxy
public class MainConfig {

    @Bean
    @ConditionalOnMissingBean
    public CacheStorage<String, Object> cacheStorage() {
        return new CacheStorage<>();
    }

    @Bean
    @ConditionalOnMissingBean
    public CachedAspect cachedAspect(CacheStorage<String, Object> cacheStorage) {
        return new CachedAspect(cacheStorage);
    }
}
