package br.com.robson.robsso_ui_bff.domain.port;

import br.com.robson.robsso_ui_bff.domain.model.BootstrapResponse;
import br.com.robson.robsso_ui_bff.domain.model.ModuleSchema;

import java.util.Optional;

public interface CachePort {
    Optional<BootstrapResponse> getBootstrap(String userId);
    void setBootstrap(String userId, BootstrapResponse response);
    Optional<ModuleSchema> getModule(String moduleKey);
    void setModule(String moduleKey, ModuleSchema moduleSchema);
    void evictAll();
}
