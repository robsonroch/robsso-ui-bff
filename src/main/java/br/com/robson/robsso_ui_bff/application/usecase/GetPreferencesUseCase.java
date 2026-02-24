package br.com.robson.robsso_ui_bff.application.usecase;

import br.com.robson.robsso_ui_bff.domain.model.UserPreferences;
import br.com.robson.robsso_ui_bff.domain.port.JwtContextPort;
import br.com.robson.robsso_ui_bff.domain.port.UserPreferencesRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GetPreferencesUseCase {

    private final JwtContextPort jwtContextPort;
    private final UserPreferencesRepositoryPort preferencesRepository;

    public UserPreferences execute() {
        String userId = jwtContextPort.getCurrentUser().getId();
        return preferencesRepository.findByUserId(userId)
                .orElseGet(() -> UserPreferences.builder().build());
    }
}
