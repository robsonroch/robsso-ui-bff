package br.com.robson.robsso_ui_bff.infrastructure.mongo;

import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface UiSchemaMongoRepository extends MongoRepository<UiSchemaDocument, String> {
    Optional<UiSchemaDocument> findByModuleKey(String moduleKey);
}
