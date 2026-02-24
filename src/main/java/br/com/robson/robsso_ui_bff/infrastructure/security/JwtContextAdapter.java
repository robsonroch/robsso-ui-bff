package br.com.robson.robsso_ui_bff.infrastructure.security;

import br.com.robson.robsso_ui_bff.domain.model.UserContext;
import br.com.robson.robsso_ui_bff.domain.port.JwtContextPort;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;

@Component
public class JwtContextAdapter implements JwtContextPort {

    @Override
    public UserContext getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (!(authentication instanceof JwtAuthenticationToken jwtAuth)) {
            return UserContext.builder().id("anonymous").roles(List.of()).permissions(List.of()).build();
        }
        Jwt jwt = jwtAuth.getToken();
        String sub = jwt.getSubject();
        List<String> roles = jwt.getClaimAsStringList("roles");
        List<String> permissions = jwt.getClaimAsStringList("permissions");
        return UserContext.builder()
                .id(sub)
                .name(jwt.getClaimAsString("name"))
                .roles(roles == null ? Collections.emptyList() : roles)
                .permissions(permissions == null ? Collections.emptyList() : permissions)
                .build();
    }
}
