package br.com.robson.robsso_ui_bff.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DataSourceSchema {
    private String service;
    private String resource;
    private DataSourceAction list;
    private DataSourceAction get;
    private DataSourceAction create;
    private DataSourceAction update;
    private DataSourceAction delete;
}
