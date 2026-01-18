package ru.sapegin.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.core.KafkaTemplate;
import ru.sapegin.aspect.*;
import ru.sapegin.service.impl.LogServiceImpl;
import ru.sapegin.util.CacheStorage;
import ru.sapegin.util.ErrorLogStorage;

@Configuration
public class MainConfig {

    @Bean
    @ConditionalOnMissingBean
    public CacheStorage<String, Object> cacheStorage(CachedProperties cachedProperties) {
        return new CacheStorage<>(cachedProperties);
    }

    @Bean
    @ConditionalOnProperty(value = "sapegin.aspect.cached.enabled", havingValue = "true", matchIfMissing = true)
    public CachedAspect cachedAspect(CacheStorage<String, Object> cacheStorage) {
        return new CachedAspect(cacheStorage);
    }

    @Bean
    @ConditionalOnBean(KafkaTemplate.class)
    @ConditionalOnProperty(value = "sapegin.aspect.metric.enabled", havingValue = "true", matchIfMissing = true)
    public MetricAspect metricAspect(KafkaTemplate<String, Object> kafkaTemplate,
                                     ObjectMapper objectMapper,
                                     MetricProperties metricProperties) {
        return new MetricAspect(kafkaTemplate, objectMapper, metricProperties);
    }

    @Bean
    @ConditionalOnBean(LogServiceImpl.class)
    @ConditionalOnProperty(value = "sapegin.aspect.income-request.enabled", havingValue = "true", matchIfMissing = true)
    public HttpIncomeRequestLogAspect httpIncomeRequestLogAspect(LogServiceImpl logService) {
        return new HttpIncomeRequestLogAspect(logService);
    }

    @Bean
    @ConditionalOnBean(LogServiceImpl.class)
    @ConditionalOnProperty(value = "sapegin.aspect.outcome-request.enabled", havingValue = "true", matchIfMissing = true)
    public HttpOutcomeRequestLogAspect httpOutcomeRequestLog(LogServiceImpl logService) {
        return new HttpOutcomeRequestLogAspect(logService);
    }

    @Bean
    @ConditionalOnBean(ErrorLogStorage.class)
    @ConditionalOnProperty(value = "sapegin.aspect.log-datasource.enabled", havingValue = "true", matchIfMissing = true)
    public LogDatasourceErrorAspect logDatasourceErrorAspect(
            KafkaTemplate<String, Object> kafkaTemplate,
            ErrorLogStorage errorLogStorage
    ) {
        return new LogDatasourceErrorAspect(kafkaTemplate, errorLogStorage);
    }
}
