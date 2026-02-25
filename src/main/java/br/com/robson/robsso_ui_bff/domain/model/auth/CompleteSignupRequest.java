package br.com.robson.robsso_ui_bff.domain.model.auth;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CompleteSignupRequest {
    private String token;
    private String password;
    private String fullName;
}