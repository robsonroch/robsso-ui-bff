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
public class AssignmentSchema {
    private String key;
    private String title;
    private String type;
    private AssignmentEndpoint source;
    private AssignmentEndpoint load;
    private AssignmentEndpoint save;
    private List<String> requiredAny;
    private List<String> requiredAll;
}
