package br.com.robson.robsso_ui_bff.infrastructure.mongo;

import br.com.robson.robsso_ui_bff.domain.model.UserPreferences;
import br.com.robson.robsso_ui_bff.domain.port.UserPreferencesRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class UserPreferencesRepositoryAdapter implements UserPreferencesRepositoryPort {

    private final UserPreferencesMongoRepository repository;
    private final UserPreferencesMapper mapper;

    @Override
    public Optional<UserPreferences> findByUserId(String userId) {
        return repository.findById(userId).map(mapper::toDomain);
    }

    @Override
    public UserPreferences save(String userId, UserPreferences preferences) {
        UserPreferencesDocument document = repository.findById(userId).orElseGet(UserPreferencesDocument::new);
        document.setId(userId);
        mapper.updateDocument(preferences, document);
        return mapper.toDomain(repository.save(document));
    }
}
