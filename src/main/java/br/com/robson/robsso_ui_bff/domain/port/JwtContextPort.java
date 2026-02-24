package br.com.robson.robsso_ui_bff.domain.port;

import br.com.robson.robsso_ui_bff.domain.model.UserContext;

public interface JwtContextPort {
    UserContext getCurrentUser();
}
