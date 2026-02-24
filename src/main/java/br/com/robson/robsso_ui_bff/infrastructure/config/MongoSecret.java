package br.com.robson.robsso_ui_bff.infrastructure.config;

import lombok.Data;

@Data
public class MongoSecret {
    private String uri;
    private String database;
}
