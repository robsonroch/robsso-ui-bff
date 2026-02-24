package br.com.robson.robsso_ui_bff.infrastructure.redis;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Data
@ConfigurationProperties(prefix = "cache")
public class CacheProperties {
    private int bootstrapTtlSeconds = 60;
    private int schemaTtlSeconds = 300;
}
