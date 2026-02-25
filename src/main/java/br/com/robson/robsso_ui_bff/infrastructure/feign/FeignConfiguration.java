package br.com.robson.robsso_ui_bff.infrastructure.feign;

import br.com.robson.robsso_ui_bff.infrastructure.config.CorrelationIdFilter;
import feign.RequestInterceptor;
import org.slf4j.MDC;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;

@Configuration
public class FeignConfiguration {

    @Bean
    public RequestInterceptor correlationIdAndAuthInterceptor() {
        return template -> {
            String correlationId = MDC.get(CorrelationIdFilter.CORRELATION_ID_MDC_KEY);
            if (correlationId != null && !correlationId.isBlank()) {
                template.header(CorrelationIdFilter.CORRELATION_ID_HEADER, correlationId);
            }

            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            if (authentication instanceof JwtAuthenticationToken jwtAuth) {
                String tokenValue = jwtAuth.getToken().getTokenValue();
                if (tokenValue != null && !tokenValue.isBlank()) {
                    template.header("Authorization", "Bearer " + tokenValue);
                }
            }
        };
    }
}