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
public class ModuleSchema {
    private String key;
    private String label;
    private String icon;
    private Integer order;
    private String entryRoute;
    private List<String> requiredAny;
    private List<String> requiredAll;
    private List<PageSchema> pages;
}
