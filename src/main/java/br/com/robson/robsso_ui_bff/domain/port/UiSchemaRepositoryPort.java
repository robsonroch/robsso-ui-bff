package br.com.robson.robsso_ui_bff.domain.port;

import br.com.robson.robsso_ui_bff.domain.model.ModuleSchema;

import java.util.List;
import java.util.Optional;

public interface UiSchemaRepositoryPort {
    List<ModuleSchema> findAll();
    Optional<ModuleSchema> findByModuleKey(String moduleKey);
}
