package br.com.robson.robsso_ui_bff.application.usecase;

import br.com.robson.robsso_ui_bff.domain.model.auth.*;
import br.com.robson.robsso_ui_bff.domain.port.AuthorizationServerPort;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthUseCase {

    private final AuthorizationServerPort authorizationServerPort;

    public ResponseEntity<TokenResponse> login(LoginRequest request) {
        return authorizationServerPort.login(request);
    }

    public ResponseEntity<PreSignupResponse> preSignup(PreSignupRequest request) {
        return authorizationServerPort.preSignup(request);
    }

    public ResponseEntity<TokenValidationResponse> validatePreSignup(String token) {
        return authorizationServerPort.validatePreSignup(token);
    }

    public ResponseEntity<CompleteSignupResponse> completeSignup(CompleteSignupRequest request) {
        return authorizationServerPort.completeSignup(request);
    }

    public ResponseEntity<GenericMessageResponse> requestPasswordReset(PasswordResetRequest request) {
        return authorizationServerPort.requestPasswordReset(request);
    }

    public ResponseEntity<TokenValidationResponse> validatePasswordReset(String token) {
        return authorizationServerPort.validatePasswordReset(token);
    }

    public ResponseEntity<GenericMessageResponse> completePasswordReset(CompletePasswordResetRequest request) {
        return authorizationServerPort.completePasswordReset(request);
    }

    public ResponseEntity<GenericMessageResponse> changePassword(ChangePasswordRequest request) {
        return authorizationServerPort.changePassword(request);
    }
}