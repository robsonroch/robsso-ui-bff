package br.com.robson.robsso_ui_bff.infrastructure.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Data
@ConfigurationProperties(prefix = "secrets")
public class SecretsManagerProperties {
    private String endpoint;
    private String region;
    private String accessKey;
    private String secretKey;
    private String mongoName;
    private String redisName;
}
