package ru.sapegin.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Getter
@Setter
@ConfigurationProperties(prefix = "sapegin.aspect.income-request")
public class IncomeRequestProperties {

    private boolean enabled = true;
}
