package ru.sapegin.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Getter
@Setter
@ConfigurationProperties(prefix = "sapegin.aspect.cached")
public class CachedProperties {

    private boolean enabled = true;

    private long timeLimit = 10000;
}
