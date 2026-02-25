package br.com.robson.robsso_ui_bff.adapter.mapper;

import br.com.robson.robsso_ui_bff.domain.model.admin.*;
import br.com.robson.robsso_ui_bff.domain.model.auth.*;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AuthAdminMapper {

    LoginRequest toDomain(br.com.robson.robsso_ui_bff.adapter.rest.dto.LoginRequest source);

    PreSignupRequest toDomain(br.com.robson.robsso_ui_bff.adapter.rest.dto.PreSignupRequest source);

    CompleteSignupRequest toDomain(br.com.robson.robsso_ui_bff.adapter.rest.dto.CompleteSignupRequest source);

    PasswordResetRequest toDomain(br.com.robson.robsso_ui_bff.adapter.rest.dto.PasswordResetRequest source);

    CompletePasswordResetRequest toDomain(br.com.robson.robsso_ui_bff.adapter.rest.dto.CompletePasswordResetRequest source);

    ChangePasswordRequest toDomain(br.com.robson.robsso_ui_bff.adapter.rest.dto.ChangePasswordRequest source);

    AssignRolesRequest toDomain(br.com.robson.robsso_ui_bff.adapter.rest.dto.AssignRolesRequest source);

    AssignPermissionsRequest toDomain(br.com.robson.robsso_ui_bff.adapter.rest.dto.AssignPermissionsRequest source);

    CreateRoleRequest toDomain(br.com.robson.robsso_ui_bff.adapter.rest.dto.CreateRoleRequest source);

    UpdateRoleRequest toDomain(br.com.robson.robsso_ui_bff.adapter.rest.dto.UpdateRoleRequest source);

    CreatePermissionRequest toDomain(br.com.robson.robsso_ui_bff.adapter.rest.dto.CreatePermissionRequest source);

    UpdatePermissionRequest toDomain(br.com.robson.robsso_ui_bff.adapter.rest.dto.UpdatePermissionRequest source);

    br.com.robson.robsso_ui_bff.adapter.rest.dto.TokenResponse toDto(TokenResponse source);

    br.com.robson.robsso_ui_bff.adapter.rest.dto.PreSignupResponse toDto(PreSignupResponse source);

    br.com.robson.robsso_ui_bff.adapter.rest.dto.TokenValidationResponse toDto(TokenValidationResponse source);

    br.com.robson.robsso_ui_bff.adapter.rest.dto.CompleteSignupResponse toDto(CompleteSignupResponse source);

    br.com.robson.robsso_ui_bff.adapter.rest.dto.GenericMessageResponse toDto(GenericMessageResponse source);

    br.com.robson.robsso_ui_bff.adapter.rest.dto.UserResponse toDto(UserResponse source);

    br.com.robson.robsso_ui_bff.adapter.rest.dto.RoleResponse toDto(RoleResponse source);

    br.com.robson.robsso_ui_bff.adapter.rest.dto.PermissionResponse toDto(PermissionResponse source);

    br.com.robson.robsso_ui_bff.adapter.rest.dto.PaginatedUsersResponse toDto(PaginatedUsersResponse source);

    br.com.robson.robsso_ui_bff.adapter.rest.dto.PaginatedRolesResponse toDto(PaginatedRolesResponse source);

    br.com.robson.robsso_ui_bff.adapter.rest.dto.PaginatedPermissionsResponse toDto(PaginatedPermissionsResponse source);

    br.com.robson.robsso_ui_bff.adapter.rest.dto.PageMeta toDto(PageMeta source);
}