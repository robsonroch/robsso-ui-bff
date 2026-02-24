package br.com.robson.robsso_ui_bff.infrastructure.mongo;

import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserPreferencesMongoRepository extends MongoRepository<UserPreferencesDocument, String> {
}
