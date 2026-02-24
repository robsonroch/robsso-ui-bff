package br.com.robson.robsso_ui_bff.domain.port;

import br.com.robson.robsso_ui_bff.domain.model.UserPreferences;

import java.util.Optional;

public interface UserPreferencesRepositoryPort {
    Optional<UserPreferences> findByUserId(String userId);
    UserPreferences save(String userId, UserPreferences preferences);
}
