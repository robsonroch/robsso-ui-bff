package br.com.robson.robsso_ui_bff.infrastructure.feign;

import br.com.robson.robsso_ui_bff.domain.model.admin.*;
import br.com.robson.robsso_ui_bff.domain.model.auth.*;
import br.com.robson.robsso_ui_bff.domain.port.AuthorizationServerPort;
import br.com.robson.robsso_ui_bff.adapter.exception.AuthorizationServerTimeoutException;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import io.github.resilience4j.timelimiter.TimeLimiter;
import io.github.resilience4j.timelimiter.TimeLimiterRegistry;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeoutException;
import java.util.function.Supplier;

@Component
@RequiredArgsConstructor
@CircuitBreaker(name = "authorizationServer")
public class AuthorizationServerGateway implements AuthorizationServerPort {

    private final AuthorizationServerClient client;
    private final TimeLimiterRegistry timeLimiterRegistry;
    private final ExecutorService authorizationExecutor;

    @Override
    public ResponseEntity<TokenResponse> login(LoginRequest request) {
        return executeCritical("login", () -> client.login(request));
    }

    @Override
    public ResponseEntity<PreSignupResponse> preSignup(PreSignupRequest request) {
        return client.preSignup(request);
    }

    @Override
    @Retry(name = "authorizationServerGet")
    public ResponseEntity<TokenValidationResponse> validatePreSignup(String token) {
        return client.validatePreSignup(token);
    }

    @Override
    public ResponseEntity<CompleteSignupResponse> completeSignup(CompleteSignupRequest request) {
        return executeCritical("completeSignup", () -> client.completeSignup(request));
    }

    @Override
    public ResponseEntity<GenericMessageResponse> requestPasswordReset(PasswordResetRequest request) {
        return client.requestPasswordReset(request);
    }

    @Override
    @Retry(name = "authorizationServerGet")
    public ResponseEntity<TokenValidationResponse> validatePasswordReset(String token) {
        return client.validatePasswordReset(token);
    }

    @Override
    public ResponseEntity<GenericMessageResponse> completePasswordReset(CompletePasswordResetRequest request) {
        return executeCritical("completePasswordReset", () -> client.completePasswordReset(request));
    }

    @Override
    public ResponseEntity<GenericMessageResponse> changePassword(ChangePasswordRequest request) {
        return executeCritical("changePassword", () -> client.changePassword(request));
    }

    @Override
    @Retry(name = "authorizationServerGet")
    public ResponseEntity<PaginatedUsersResponse> listUsers(Integer page, Integer size, String q, String sort) {
        return client.listUsers(page, size, q, sort);
    }

    @Override
    @Retry(name = "authorizationServerGet")
    public ResponseEntity<UserResponse> getUserById(String id) {
        return client.getUserById(id);
    }

    @Override
    public ResponseEntity<UserResponse> activateUser(String id) {
        return client.activateUser(id);
    }

    @Override
    public ResponseEntity<UserResponse> deactivateUser(String id) {
        return client.deactivateUser(id);
    }

    @Override
    public ResponseEntity<UserResponse> assignRolesToUser(String id, AssignRolesRequest request) {
        return client.assignRolesToUser(id, request);
    }

    @Override
    public ResponseEntity<UserResponse> removeRolesFromUser(String id, AssignRolesRequest request) {
        return client.removeRolesFromUser(id, request);
    }

    @Override
    public ResponseEntity<UserResponse> assignPermissionsToUser(String id, AssignPermissionsRequest request) {
        return client.assignPermissionsToUser(id, request);
    }

    @Override
    public ResponseEntity<UserResponse> removePermissionsFromUser(String id, AssignPermissionsRequest request) {
        return client.removePermissionsFromUser(id, request);
    }

    @Override
    @Retry(name = "authorizationServerGet")
    public ResponseEntity<PaginatedRolesResponse> listRoles() {
        return client.listRoles();
    }

    @Override
    public ResponseEntity<RoleResponse> createRole(CreateRoleRequest request) {
        return client.createRole(request);
    }

    @Override
    @Retry(name = "authorizationServerGet")
    public ResponseEntity<RoleResponse> getRoleById(String id) {
        return client.getRoleById(id);
    }

    @Override
    public ResponseEntity<RoleResponse> updateRole(String id, UpdateRoleRequest request) {
        return client.updateRole(id, request);
    }

    @Override
    public ResponseEntity<Void> deleteRole(String id) {
        return client.deleteRole(id);
    }

    @Override
    @Retry(name = "authorizationServerGet")
    public ResponseEntity<PaginatedPermissionsResponse> listRolePermissions(String id) {
        return client.listRolePermissions(id);
    }

    @Override
    public ResponseEntity<RoleResponse> assignPermissionToRole(String id, AssignPermissionsRequest request) {
        return client.assignPermissionToRole(id, request);
    }

    @Override
    public ResponseEntity<RoleResponse> removePermissionFromRole(String id, AssignPermissionsRequest request) {
        return client.removePermissionFromRole(id, request);
    }

    @Override
    @Retry(name = "authorizationServerGet")
    public ResponseEntity<PaginatedPermissionsResponse> listPermissions() {
        return client.listPermissions();
    }

    @Override
    public ResponseEntity<PermissionResponse> createPermission(CreatePermissionRequest request) {
        return client.createPermission(request);
    }

    @Override
    @Retry(name = "authorizationServerGet")
    public ResponseEntity<PermissionResponse> getPermissionById(String id) {
        return client.getPermissionById(id);
    }

    @Override
    public ResponseEntity<PermissionResponse> updatePermission(String id, UpdatePermissionRequest request) {
        return client.updatePermission(id, request);
    }

    @Override
    public ResponseEntity<Void> deletePermission(String id) {
        return client.deletePermission(id);
    }

    private <T> ResponseEntity<T> executeCritical(String operation, Supplier<ResponseEntity<T>> supplier) {
        TimeLimiter timeLimiter = timeLimiterRegistry.timeLimiter("authorizationServerCritical");
        try {
            return timeLimiter.executeFutureSupplier(() ->
                    CompletableFuture.supplyAsync(supplier, authorizationExecutor)
            );
        } catch (Exception ex) {
            if (ex instanceof TimeoutException timeoutException) {
                throw new AuthorizationServerTimeoutException(operation, timeoutException);
            }
            if (ex instanceof RuntimeException runtimeException) {
                throw runtimeException;
            }
            throw new AuthorizationServerTimeoutException(operation, ex);
        }
    }
}