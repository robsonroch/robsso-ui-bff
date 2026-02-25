package br.com.robson.robsso_ui_bff.adapter.rest;

import br.com.robson.robsso_ui_bff.adapter.mapper.AuthAdminMapper;
import br.com.robson.robsso_ui_bff.adapter.rest.api.AuthApiDelegate;
import br.com.robson.robsso_ui_bff.adapter.rest.dto.ChangePasswordRequest;
import br.com.robson.robsso_ui_bff.adapter.rest.dto.CompletePasswordResetRequest;
import br.com.robson.robsso_ui_bff.adapter.rest.dto.CompleteSignupRequest;
import br.com.robson.robsso_ui_bff.adapter.rest.dto.CompleteSignupResponse;
import br.com.robson.robsso_ui_bff.adapter.rest.dto.GenericMessageResponse;
import br.com.robson.robsso_ui_bff.adapter.rest.dto.LoginRequest;
import br.com.robson.robsso_ui_bff.adapter.rest.dto.PasswordResetRequest;
import br.com.robson.robsso_ui_bff.adapter.rest.dto.PreSignupRequest;
import br.com.robson.robsso_ui_bff.adapter.rest.dto.PreSignupResponse;
import br.com.robson.robsso_ui_bff.adapter.rest.dto.TokenResponse;
import br.com.robson.robsso_ui_bff.adapter.rest.dto.TokenValidationResponse;
import br.com.robson.robsso_ui_bff.application.usecase.AuthUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.function.Function;

@Service
@RequiredArgsConstructor
public class AuthApiDelegateImpl implements AuthApiDelegate {

    private final AuthUseCase authUseCase;
    private final AuthAdminMapper mapper;

    @Override
    public ResponseEntity<TokenResponse> login(LoginRequest loginRequest) {
        ResponseEntity<br.com.robson.robsso_ui_bff.domain.model.auth.TokenResponse> response =
                authUseCase.login(mapper.toDomain(loginRequest));
        return mapResponse(response, mapper::toDto);
    }

    @Override
    public ResponseEntity<PreSignupResponse> preSignup(PreSignupRequest preSignupRequest) {
        ResponseEntity<br.com.robson.robsso_ui_bff.domain.model.auth.PreSignupResponse> response =
                authUseCase.preSignup(mapper.toDomain(preSignupRequest));
        return mapResponse(response, mapper::toDto);
    }

    @Override
    public ResponseEntity<TokenValidationResponse> validatePreSignup(String token) {
        ResponseEntity<br.com.robson.robsso_ui_bff.domain.model.auth.TokenValidationResponse> response =
                authUseCase.validatePreSignup(token);
        return mapResponse(response, mapper::toDto);
    }

    @Override
    public ResponseEntity<CompleteSignupResponse> completeSignup(CompleteSignupRequest completeSignupRequest) {
        ResponseEntity<br.com.robson.robsso_ui_bff.domain.model.auth.CompleteSignupResponse> response =
                authUseCase.completeSignup(mapper.toDomain(completeSignupRequest));
        return mapResponse(response, mapper::toDto);
    }

    @Override
    public ResponseEntity<GenericMessageResponse> requestPasswordReset(PasswordResetRequest passwordResetRequest) {
        ResponseEntity<br.com.robson.robsso_ui_bff.domain.model.auth.GenericMessageResponse> response =
                authUseCase.requestPasswordReset(mapper.toDomain(passwordResetRequest));
        return mapResponse(response, mapper::toDto);
    }

    @Override
    public ResponseEntity<TokenValidationResponse> validatePasswordReset(String token) {
        ResponseEntity<br.com.robson.robsso_ui_bff.domain.model.auth.TokenValidationResponse> response =
                authUseCase.validatePasswordReset(token);
        return mapResponse(response, mapper::toDto);
    }

    @Override
    public ResponseEntity<GenericMessageResponse> completePasswordReset(CompletePasswordResetRequest completePasswordResetRequest) {
        ResponseEntity<br.com.robson.robsso_ui_bff.domain.model.auth.GenericMessageResponse> response =
                authUseCase.completePasswordReset(mapper.toDomain(completePasswordResetRequest));
        return mapResponse(response, mapper::toDto);
    }

    @Override
    public ResponseEntity<GenericMessageResponse> changePassword(ChangePasswordRequest changePasswordRequest) {
        ResponseEntity<br.com.robson.robsso_ui_bff.domain.model.auth.GenericMessageResponse> response =
                authUseCase.changePassword(mapper.toDomain(changePasswordRequest));
        return mapResponse(response, mapper::toDto);
    }

    private <S, T> ResponseEntity<T> mapResponse(ResponseEntity<S> source, Function<S, T> mapperFunction) {
        HttpHeaders headers = new HttpHeaders();
        headers.putAll(source.getHeaders());
        if (source.getBody() == null) {
            return new ResponseEntity<>(headers, source.getStatusCode());
        }
        return new ResponseEntity<>(mapperFunction.apply(source.getBody()), headers, source.getStatusCode());
    }
}