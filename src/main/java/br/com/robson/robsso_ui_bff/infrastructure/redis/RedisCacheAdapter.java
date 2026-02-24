package br.com.robson.robsso_ui_bff.infrastructure.redis;

import br.com.robson.robsso_ui_bff.domain.model.BootstrapResponse;
import br.com.robson.robsso_ui_bff.domain.model.ModuleSchema;
import br.com.robson.robsso_ui_bff.domain.port.CachePort;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class RedisCacheAdapter implements CachePort {

    private static final String BOOTSTRAP_PREFIX = "ui:bootstrap:";
    private static final String MODULE_PREFIX = "ui:module:";

    private final RedisTemplate<String, Object> redisTemplate;
    private final CacheProperties cacheProperties;

    @Override
    public Optional<BootstrapResponse> getBootstrap(String userId) {
        Object value = redisTemplate.opsForValue().get(BOOTSTRAP_PREFIX + userId);
        return Optional.ofNullable((BootstrapResponse) value);
    }

    @Override
    public void setBootstrap(String userId, BootstrapResponse response) {
        redisTemplate.opsForValue().set(
                BOOTSTRAP_PREFIX + userId,
                response,
                Duration.ofSeconds(cacheProperties.getBootstrapTtlSeconds())
        );
    }

    @Override
    public Optional<ModuleSchema> getModule(String moduleKey) {
        Object value = redisTemplate.opsForValue().get(MODULE_PREFIX + moduleKey);
        return Optional.ofNullable((ModuleSchema) value);
    }

    @Override
    public void setModule(String moduleKey, ModuleSchema moduleSchema) {
        redisTemplate.opsForValue().set(
                MODULE_PREFIX + moduleKey,
                moduleSchema,
                Duration.ofSeconds(cacheProperties.getSchemaTtlSeconds())
        );
    }

    @Override
    public void evictAll() {
        var keys = redisTemplate.keys("ui:*");
        if (keys != null && !keys.isEmpty()) {
            redisTemplate.delete(keys);
        }
    }
}
