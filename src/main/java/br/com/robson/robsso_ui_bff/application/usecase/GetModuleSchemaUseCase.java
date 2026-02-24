package br.com.robson.robsso_ui_bff.application.usecase;

import br.com.robson.robsso_ui_bff.domain.model.ModuleSchema;
import br.com.robson.robsso_ui_bff.domain.model.UserContext;
import br.com.robson.robsso_ui_bff.domain.port.CachePort;
import br.com.robson.robsso_ui_bff.domain.port.JwtContextPort;
import br.com.robson.robsso_ui_bff.domain.port.UiSchemaRepositoryPort;
import br.com.robson.robsso_ui_bff.domain.service.PermissionFilterService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class GetModuleSchemaUseCase {

    private final UiSchemaRepositoryPort schemaRepository;
    private final CachePort cachePort;
    private final JwtContextPort jwtContextPort;
    private final PermissionFilterService permissionFilterService;

    public ModuleSchema execute(String moduleKey) {
        return cachePort.getModule(moduleKey)
                .orElseGet(() -> buildAndCache(moduleKey));
    }

    private ModuleSchema buildAndCache(String moduleKey) {
        UserContext user = jwtContextPort.getCurrentUser();
        ModuleSchema module = schemaRepository.findByModuleKey(moduleKey)
                .orElse(null);
        if (module == null) {
            return null;
        }
        ModuleSchema filtered = permissionFilterService.filterModule(module, Set.copyOf(user.getPermissions()));
        if (filtered != null) {
            cachePort.setModule(moduleKey, filtered);
        }
        return filtered;
    }
}
