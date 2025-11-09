package com.microservices.customerservice.config;


import lombok.*;
import lombok.experimental.FieldDefaults;
import org.springframework.boot.context.properties.ConfigurationProperties;
@FieldDefaults(level = AccessLevel.PRIVATE)
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
@ConfigurationProperties(prefix = "global.params")
public class GlobalConfig{
    int g1;
    int g2;
}
