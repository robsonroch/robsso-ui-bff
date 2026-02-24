package br.com.robson.robsso_ui_bff.infrastructure.config;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

@Configuration
@RequiredArgsConstructor
@EnableMongoRepositories(basePackages = "br.com.robson.robsso_ui_bff.infrastructure.mongo")
public class MongoConfiguration {

    private final SecretManagerConfiguration secretManagerConfiguration;
    private final SecretsManagerProperties secrets;

    @Bean
    public MongoSecret mongoSecret() {
        return secretManagerConfiguration.getSecretProperties(secrets.getMongoName(), MongoSecret.class);
    }

    @Bean
    public MongoClient mongoClient(MongoSecret mongoSecret) {
        return MongoClients.create(mongoSecret.getUri());
    }

    @Bean
    public MongoTemplate mongoTemplate(MongoClient mongoClient, MongoSecret mongoSecret) {
        return new MongoTemplate(mongoClient, mongoSecret.getDatabase());
    }
}
