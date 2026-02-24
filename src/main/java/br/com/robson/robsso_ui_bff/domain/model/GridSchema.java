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
public class GridSchema {
    private String rowId;
    private List<SortSchema> defaultSort;
    private List<GridColumnSchema> columns;
    private List<GridActionSchema> actions;
    private List<TopBarActionSchema> topBar;
}
