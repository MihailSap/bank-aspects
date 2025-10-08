package ru.sapegin.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.kafka.core.KafkaTemplate;
import ru.sapegin.aspect.CachedAspect;
import ru.sapegin.aspect.HttpIncomeRequestLogAspect;
import ru.sapegin.aspect.HttpOutcomeRequestLogAspect;
import ru.sapegin.aspect.MetricAspect;
import ru.sapegin.service.impl.LogServiceImpl;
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

    @Bean
    @ConditionalOnMissingBean
    public MetricAspect metricAspect(KafkaTemplate<String, Object> kafkaTemplate, ObjectMapper objectMapper) {
        return new MetricAspect(kafkaTemplate, objectMapper);
    }

    @Bean
    @ConditionalOnBean(LogServiceImpl.class)
    @ConditionalOnMissingBean
    public HttpIncomeRequestLogAspect httpIncomeRequestLogAspect(LogServiceImpl logService) {
        return new HttpIncomeRequestLogAspect(logService);
    }

    @Bean
    @ConditionalOnBean(LogServiceImpl.class)
    @ConditionalOnMissingBean
    public HttpOutcomeRequestLogAspect httpOutcomeRequestLog(LogServiceImpl logService) {
        return new HttpOutcomeRequestLogAspect(logService);
    }
}
