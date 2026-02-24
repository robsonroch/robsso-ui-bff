package br.com.robson.robsso_ui_bff.infrastructure.config;

import lombok.Data;

@Data
public class RedisSecret {
    private String host;
    private int port;
}
