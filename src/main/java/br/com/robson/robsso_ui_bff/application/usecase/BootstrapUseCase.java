package br.com.robson.robsso_ui_bff.application.usecase;




































































import br.com.robson.robsso_ui_bff.domain.model.*;
import br.com.robson.robsso_ui_bff.domain.port.CachePort;
import br.com.robson.robsso_ui_bff.domain.port.JwtContextPort;
import br.com.robson.robsso_ui_bff.domain.port.UiSchemaRepositoryPort;
import br.com.robson.robsso_ui_bff.domain.port.UserPreferencesRepositoryPort;
import br.com.robson.robsso_ui_bff.domain.service.PermissionFilterService;
import br.com.robson.robsso_ui_bff.infrastructure.config.AppConfigProperties;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class BootstrapUseCase {

    private final JwtContextPort jwtContextPort;
    private final UiSchemaRepositoryPort uiSchemaRepositoryPort;
    private final UserPreferencesRepositoryPort userPreferencesRepositoryPort;
    private final PermissionFilterService permissionFilterService;
    private final CachePort cachePort;
    private final AppConfigProperties appConfigProperties;

    public BootstrapResponse execute() {
        UserContext user = jwtContextPort.getCurrentUser();
        return cachePort.getBootstrap(user.getId())
                .orElseGet(() -> buildAndCache(user));
    }

    private BootstrapResponse buildAndCache(UserContext user) {
        List<ModuleSchema> modules = uiSchemaRepositoryPort.findAll();
        List<ModuleSchema> filteredModules = permissionFilterService.filterModules(modules, Set.copyOf(user.getPermissions()));
        UserPreferences preferences = userPreferencesRepositoryPort
                .findByUserId(user.getId())
                .orElse(UserPreferences.builder().build());

        AppConfig appConfig = AppConfig.builder()
                .key(appConfigProperties.getKey())
                .version(appConfigProperties.getVersion())
                .shell(ShellConfig.builder()
                        .header(HeaderConfig.builder()
                                .showNotifications(appConfigProperties.isShowNotifications())
                                .showUserMenu(appConfigProperties.isShowUserMenu())
                                .build())
                        .sidebar(SidebarConfig.builder()
                                .collapsedDefault(appConfigProperties.isSidebarCollapsedDefault())
                                .build())
                        .build())
                .build();
        appConfig.setBuild(appConfigProperties.getBuild());

        BootstrapResponse response = BootstrapResponse.builder()
                .app(appConfig)
                .user(user)
                .preferences(preferences)
                .modules(filteredModules)
                .build();

        cachePort.setBootstrap(user.getId(), response);
        return response;
    }
}
