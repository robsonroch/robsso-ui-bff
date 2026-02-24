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
public class BootstrapResponse {
    private AppConfig app;
    private UserContext user;
    private UserPreferences preferences;
    private List<ModuleSchema> modules;
}
