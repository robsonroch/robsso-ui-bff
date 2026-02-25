package br.com.robson.robsso_ui_bff.infrastructure.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Configuration
public class AuthorizationServerResilienceConfig {

    @Bean(destroyMethod = "shutdown")
    public ExecutorService authorizationExecutor() {
        return Executors.newFixedThreadPool(8);
    }
}