package br.com.robson.robsso_ui_bff.infrastructure.mongo;

import br.com.robson.robsso_ui_bff.domain.model.ModuleSchema;
import br.com.robson.robsso_ui_bff.domain.port.UiSchemaRepositoryPort;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class UiSchemaRepositoryAdapter implements UiSchemaRepositoryPort {

    private final UiSchemaMongoRepository repository;
    private final ObjectMapper objectMapper;

    @Override
    public List<ModuleSchema> findAll() {
        return repository.findAll().stream()
                .map(this::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<ModuleSchema> findByModuleKey(String moduleKey) {
        return repository.findByModuleKey(moduleKey)
                .map(this::toDomain);
    }

    private ModuleSchema toDomain(UiSchemaDocument document) {
        if (document.getSchema() == null) {
            return null;
        }
        ModuleSchema schema = objectMapper.convertValue(document.getSchema(), ModuleSchema.class);
        if (schema.getKey() == null) {
            schema.setKey(document.getModuleKey());
        }
        return schema;
    }
}
