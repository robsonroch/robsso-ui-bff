package br.com.robson.robsso_ui_bff.infrastructure.mongo;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import java.io.InputStream;
import java.util.List;

@Component
@RequiredArgsConstructor
public class UiSchemaSeeder {

    private final UiSchemaMongoRepository repository;
    private final ObjectMapper objectMapper;

    @PostConstruct
    public void seedSchemas() {
        if (repository.count() > 0) {
            return;
        }
        try (InputStream inputStream = new ClassPathResource("ui-schema/modules.json").getInputStream()) {
            List<UiSchemaSeed> seeds = objectMapper.readValue(inputStream, new TypeReference<>() {});
            for (UiSchemaSeed seed : seeds) {
                UiSchemaDocument document = new UiSchemaDocument();
                document.setModuleKey(seed.moduleKey());
                document.setVersion(seed.version());
                document.setSchema(seed.schema());
                repository.save(document);
            }
        } catch (Exception ex) {
            throw new IllegalStateException("Failed to seed UI schemas", ex);
        }
    }

    public record UiSchemaSeed(String moduleKey, String version, Object schema) {
    }
}