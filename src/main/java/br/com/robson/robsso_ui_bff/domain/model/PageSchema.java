package br.com.robson.robsso_ui_bff.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder(toBuilder = true)
@NoArgsConstructor
@AllArgsConstructor
public class PageSchema {
    private String key;
    private String type;
    private String route;
    private String label;
    private String icon;
    private Integer order;
    private List<String> requiredAny;
    private List<String> requiredAll;
    private List<TileSchema> tiles;
    private DataSourceSchema dataSource;
    private PermissionsSchema permissions;
    private GridSchema grid;
    private FormSchema forms;
}
