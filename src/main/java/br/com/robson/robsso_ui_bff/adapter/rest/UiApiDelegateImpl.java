package br.com.robson.robsso_ui_bff.adapter.rest;

import br.com.robson.robsso_ui_bff.adapter.mapper.UiMapper;
import br.com.robson.robsso_ui_bff.application.usecase.BootstrapUseCase;
import br.com.robson.robsso_ui_bff.application.usecase.GetModuleSchemaUseCase;
import br.com.robson.robsso_ui_bff.application.usecase.GetPreferencesUseCase;
import br.com.robson.robsso_ui_bff.application.usecase.ReloadSchemaUseCase;
import br.com.robson.robsso_ui_bff.application.usecase.UpdatePreferencesUseCase;
import br.com.robson.robsso_ui_bff.adapter.rest.api.UiApiDelegate;
import br.com.robson.robsso_ui_bff.adapter.rest.dto.BootstrapResponse;
import br.com.robson.robsso_ui_bff.adapter.rest.dto.ModuleSchema;
import br.com.robson.robsso_ui_bff.adapter.rest.dto.UserPreferences;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UiApiDelegateImpl implements UiApiDelegate {

    private final BootstrapUseCase bootstrapUseCase;
    private final GetModuleSchemaUseCase getModuleSchemaUseCase;
    private final GetPreferencesUseCase getPreferencesUseCase;
    private final UpdatePreferencesUseCase updatePreferencesUseCase;
    private final ReloadSchemaUseCase reloadSchemaUseCase;
    private final UiMapper mapper;

    @Override
    public ResponseEntity<BootstrapResponse> getBootstrap() {
        return ResponseEntity.ok(mapper.toDto(bootstrapUseCase.execute()));
    }

    @Override
    public ResponseEntity<ModuleSchema> getModuleSchema(String moduleKey) {
        br.com.robson.robsso_ui_bff.domain.model.ModuleSchema moduleSchema = getModuleSchemaUseCase.execute(moduleKey);
        if (moduleSchema == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(mapper.toDto(moduleSchema));
    }

    @Override
    public ResponseEntity<UserPreferences> getPreferences() {
        br.com.robson.robsso_ui_bff.domain.model.UserPreferences preferences = getPreferencesUseCase.execute();
        return ResponseEntity.ok(mapper.toDto(preferences));
    }

    @Override
    public ResponseEntity<UserPreferences> updatePreferences(UserPreferences userPreferences) {
        br.com.robson.robsso_ui_bff.domain.model.UserPreferences updated = updatePreferencesUseCase.execute(mapper.toDomain(userPreferences));
        return ResponseEntity.ok(mapper.toDto(updated));
    }

    @Override
    public ResponseEntity<Void> reloadSchema() {
        reloadSchemaUseCase.execute();
        return ResponseEntity.noContent().build();
    }
}
