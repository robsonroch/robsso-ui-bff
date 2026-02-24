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
public class PermissionsSchema {
    private List<String> view;
    private List<String> create;
    private List<String> edit;
    private List<String> delete;
}
