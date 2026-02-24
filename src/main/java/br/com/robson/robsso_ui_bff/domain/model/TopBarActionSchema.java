package br.com.robson.robsso_ui_bff.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TopBarActionSchema {
    private String key;
    private String label;
    private String icon;
    private String type;
    private String to;
    private List<String> requiredAny;
    private List<String> requiredAll;
}
