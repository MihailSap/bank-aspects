package ru.sapegin.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Getter
@Setter
@ConfigurationProperties(prefix = "sapegin.aspect.metric")
public class MetricProperties {

    private boolean enabled = true;

    private long timeLimit = 5000;
}

