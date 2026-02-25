package br.com.robson.robsso_ui_bff.infrastructure.feign;

import br.com.robson.robsso_ui_bff.domain.model.admin.*;
import br.com.robson.robsso_ui_bff.domain.model.auth.*;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(
    name = "authorizationServerClient",
    url = "${auth.server.base-url}",
    configuration = FeignConfiguration.class
)
public interface AuthorizationServerClient {

    @PostMapping("/auth/login")
    ResponseEntity<TokenResponse> login(@RequestBody LoginRequest body);

    @PostMapping("/auth/pre-signup")
    ResponseEntity<PreSignupResponse> preSignup(@RequestBody PreSignupRequest body);

    @GetMapping("/auth/pre-signup/validate")
    ResponseEntity<TokenValidationResponse> validatePreSignup(@RequestParam("token") String token);

    @PostMapping("/auth/complete-signup")
    ResponseEntity<CompleteSignupResponse> completeSignup(@RequestBody CompleteSignupRequest body);

    @PostMapping("/auth/password-reset-request")
    ResponseEntity<GenericMessageResponse> requestPasswordReset(@RequestBody PasswordResetRequest body);

    @GetMapping("/auth/password-reset/validate")
    ResponseEntity<TokenValidationResponse> validatePasswordReset(@RequestParam("token") String token);

    @PostMapping("/auth/password-reset")
    ResponseEntity<GenericMessageResponse> completePasswordReset(@RequestBody CompletePasswordResetRequest body);

    @PostMapping("/auth/change-password")
    ResponseEntity<GenericMessageResponse> changePassword(@RequestBody ChangePasswordRequest body);

    @GetMapping("/admin/users")
    ResponseEntity<PaginatedUsersResponse> listUsers(
            @RequestParam(value = "page", required = false) Integer page,
            @RequestParam(value = "size", required = false) Integer size,
            @RequestParam(value = "q", required = false) String q,
            @RequestParam(value = "sort", required = false) String sort
    );

    @GetMapping("/admin/users/{id}")
    ResponseEntity<UserResponse> getUserById(@PathVariable("id") String id);

    @PostMapping("/admin/users/{id}/activate")
    ResponseEntity<UserResponse> activateUser(@PathVariable("id") String id);

    @PostMapping("/admin/users/{id}/deactivate")
    ResponseEntity<UserResponse> deactivateUser(@PathVariable("id") String id);

    @PostMapping("/admin/users/{id}/roles")
    ResponseEntity<UserResponse> assignRolesToUser(@PathVariable("id") String id, @RequestBody AssignRolesRequest body);

    @DeleteMapping("/admin/users/{id}/roles")
    ResponseEntity<UserResponse> removeRolesFromUser(@PathVariable("id") String id, @RequestBody AssignRolesRequest body);

    @PostMapping("/admin/users/{id}/permissions")
    ResponseEntity<UserResponse> assignPermissionsToUser(@PathVariable("id") String id, @RequestBody AssignPermissionsRequest body);

    @DeleteMapping("/admin/users/{id}/permissions")
    ResponseEntity<UserResponse> removePermissionsFromUser(@PathVariable("id") String id, @RequestBody AssignPermissionsRequest body);

    @GetMapping("/admin/roles")
    ResponseEntity<PaginatedRolesResponse> listRoles();

    @PostMapping("/admin/roles")
    ResponseEntity<RoleResponse> createRole(@RequestBody CreateRoleRequest body);

    @GetMapping("/admin/roles/{id}")
    ResponseEntity<RoleResponse> getRoleById(@PathVariable("id") String id);

    @PutMapping("/admin/roles/{id}")
    ResponseEntity<RoleResponse> updateRole(@PathVariable("id") String id, @RequestBody UpdateRoleRequest body);

    @DeleteMapping("/admin/roles/{id}")
    ResponseEntity<Void> deleteRole(@PathVariable("id") String id);

    @GetMapping("/admin/roles/{id}/permissions")
    ResponseEntity<PaginatedPermissionsResponse> listRolePermissions(@PathVariable("id") String id);

    @PostMapping("/admin/roles/{id}/permissions")
    ResponseEntity<RoleResponse> assignPermissionToRole(@PathVariable("id") String id, @RequestBody AssignPermissionsRequest body);

    @DeleteMapping("/admin/roles/{id}/permissions")
    ResponseEntity<RoleResponse> removePermissionFromRole(@PathVariable("id") String id, @RequestBody AssignPermissionsRequest body);

    @GetMapping("/admin/permissions")
    ResponseEntity<PaginatedPermissionsResponse> listPermissions();

    @PostMapping("/admin/permissions")
    ResponseEntity<PermissionResponse> createPermission(@RequestBody CreatePermissionRequest body);

    @GetMapping("/admin/permissions/{id}")
    ResponseEntity<PermissionResponse> getPermissionById(@PathVariable("id") String id);

    @PutMapping("/admin/permissions/{id}")
    ResponseEntity<PermissionResponse> updatePermission(@PathVariable("id") String id, @RequestBody UpdatePermissionRequest body);

    @DeleteMapping("/admin/permissions/{id}")
    ResponseEntity<Void> deletePermission(@PathVariable("id") String id);

    @GetMapping("/.well-known/jwks.json")
    ResponseEntity<String> getJwks();
}
