package br.com.robson.robsso_ui_bff.application.usecase;

import br.com.robson.robsso_ui_bff.domain.port.CachePort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ReloadSchemaUseCase {

    private final CachePort cachePort;

    public void execute() {
        cachePort.evictAll();
    }
}
