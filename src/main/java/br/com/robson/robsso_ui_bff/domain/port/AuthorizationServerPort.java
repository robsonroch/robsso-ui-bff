package br.com.robson.robsso_ui_bff.domain.port;

import br.com.robson.robsso_ui_bff.domain.model.admin.*;
import br.com.robson.robsso_ui_bff.domain.model.auth.*;
import org.springframework.http.ResponseEntity;

public interface AuthorizationServerPort {

    ResponseEntity<TokenResponse> login(LoginRequest request);

    ResponseEntity<PreSignupResponse> preSignup(PreSignupRequest request);

    ResponseEntity<TokenValidationResponse> validatePreSignup(String token);

    ResponseEntity<CompleteSignupResponse> completeSignup(CompleteSignupRequest request);

    ResponseEntity<GenericMessageResponse> requestPasswordReset(PasswordResetRequest request);

    ResponseEntity<TokenValidationResponse> validatePasswordReset(String token);

    ResponseEntity<GenericMessageResponse> completePasswordReset(CompletePasswordResetRequest request);

    ResponseEntity<GenericMessageResponse> changePassword(ChangePasswordRequest request);

    ResponseEntity<PaginatedUsersResponse> listUsers(Integer page, Integer size, String q, String sort);

    ResponseEntity<UserResponse> getUserById(String id);

    ResponseEntity<UserResponse> activateUser(String id);

    ResponseEntity<UserResponse> deactivateUser(String id);

    ResponseEntity<UserResponse> assignRolesToUser(String id, AssignRolesRequest request);

    ResponseEntity<UserResponse> removeRolesFromUser(String id, AssignRolesRequest request);

    ResponseEntity<UserResponse> assignPermissionsToUser(String id, AssignPermissionsRequest request);

    ResponseEntity<UserResponse> removePermissionsFromUser(String id, AssignPermissionsRequest request);

    ResponseEntity<PaginatedRolesResponse> listRoles();

    ResponseEntity<RoleResponse> createRole(CreateRoleRequest request);

    ResponseEntity<RoleResponse> getRoleById(String id);

    ResponseEntity<RoleResponse> updateRole(String id, UpdateRoleRequest request);

    ResponseEntity<Void> deleteRole(String id);

    ResponseEntity<PaginatedPermissionsResponse> listRolePermissions(String id);

    ResponseEntity<RoleResponse> assignPermissionToRole(String id, AssignPermissionsRequest request);

    ResponseEntity<RoleResponse> removePermissionFromRole(String id, AssignPermissionsRequest request);

    ResponseEntity<PaginatedPermissionsResponse> listPermissions();

    ResponseEntity<PermissionResponse> createPermission(CreatePermissionRequest request);

    ResponseEntity<PermissionResponse> getPermissionById(String id);

    ResponseEntity<PermissionResponse> updatePermission(String id, UpdatePermissionRequest request);

    ResponseEntity<Void> deletePermission(String id);
}