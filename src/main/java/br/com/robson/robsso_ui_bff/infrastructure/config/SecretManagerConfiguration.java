package br.com.robson.robsso_ui_bff.infrastructure.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import software.amazon.awssdk.auth.credentials.AwsBasicCredentials;
import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.secretsmanager.SecretsManagerClient;
import software.amazon.awssdk.services.secretsmanager.model.GetSecretValueRequest;
import software.amazon.awssdk.services.secretsmanager.model.GetSecretValueResponse;

import java.net.URI;
import java.util.Base64;

@Configuration
@RequiredArgsConstructor
@EnableConfigurationProperties({SecretsManagerProperties.class, AppConfigProperties.class})
public class SecretManagerConfiguration {

    private final SecretsManagerProperties properties;
    private final ObjectMapper objectMapper;

    @Bean
    public SecretsManagerClient secretsManagerClient() {
        return SecretsManagerClient.builder()
                .endpointOverride(URI.create(properties.getEndpoint()))
                .region(Region.of(properties.getRegion()))
                .credentialsProvider(
                        StaticCredentialsProvider.create(
                                AwsBasicCredentials.create(properties.getAccessKey(), properties.getSecretKey())
                        )
                )
                .build();
    }

    public <T> T getSecretProperties(String secretKey, Class<T> clazz) {
        GetSecretValueRequest getSecretValueRequest = GetSecretValueRequest.builder().secretId(secretKey).build();
        GetSecretValueResponse getSecretValueResult = secretsManagerClient().getSecretValue(getSecretValueRequest);

        String secretString;
        if (getSecretValueResult.secretString() != null) {
            secretString = getSecretValueResult.secretString();
        } else {
            secretString = new String(Base64.getDecoder().decode(getSecretValueResult.secretBinary().asByteArray()));
        }
        try {
            return objectMapper.readValue(secretString, clazz);
        } catch (Exception ex) {
            throw new IllegalStateException("Failed to parse secret: " + secretKey, ex);
        }
    }
}
