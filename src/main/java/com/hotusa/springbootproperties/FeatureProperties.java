package com.hotusa.springbootproperties;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Setter
@Getter
@ConfigurationProperties(prefix = "app.feature")
public class FeatureProperties {

    private volatile String mensaje;
    private volatile int maxIntentos;
}