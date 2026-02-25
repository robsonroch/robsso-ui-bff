package br.com.robson.robsso_ui_bff.domain.model.admin;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserResponse {
    private UUID id;
    private String username;
    private String email;
    private String fullName;
    private Boolean enabled;
    private List<RoleResponse> roles;
    private List<PermissionResponse> permissions;
}