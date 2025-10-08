package ru.sapegin.config;

import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.kafka.core.KafkaTemplate;
import ru.sapegin.aspect.LogDatasourceErrorAspect;
import ru.sapegin.util.ErrorStorage;

@Configuration
@EnableAspectJAutoProxy
public class LogAutoConfiguration {

    @Bean
    @ConditionalOnBean(ErrorStorage.class)
    @ConditionalOnMissingBean
    public LogDatasourceErrorAspect logDatasourceErrorAspect(
            KafkaTemplate<String, Object> kafkaTemplate,
            ErrorStorage errorStorage
    ) {
        return new LogDatasourceErrorAspect(kafkaTemplate, errorStorage);
    }
}

