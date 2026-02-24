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
public class FormDefinition {
    private String route;
    private String title;
    private List<FormFieldSchema> fields;
    private DataSourceAction submit;
    private AfterSaveSchema afterSave;
}
