package br.com.robson.robsso_ui_bff.application.usecase;

import br.com.robson.robsso_ui_bff.domain.model.admin.*;
import br.com.robson.robsso_ui_bff.domain.port.AuthorizationServerPort;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AdminUseCase {

    private final AuthorizationServerPort authorizationServerPort;

    public ResponseEntity<PaginatedUsersResponse> listUsers(Integer page, Integer size, String q, String sort) {
        return authorizationServerPort.listUsers(page, size, q, sort);
    }

    public ResponseEntity<UserResponse> getUserById(String id) {
        return authorizationServerPort.getUserById(id);
    }

    public ResponseEntity<List<RoleResponse>> listUserRoles(String id) {
        ResponseEntity<UserResponse> response = authorizationServerPort.getUserById(id);
        List<RoleResponse> roles = response.getBody() != null && response.getBody().getRoles() != null
                ? response.getBody().getRoles()
                : Collections.emptyList();
        return ResponseEntity.status(response.getStatusCode()).body(roles);
    }

    public ResponseEntity<List<PermissionResponse>> listUserPermissions(String id) {
        ResponseEntity<UserResponse> response = authorizationServerPort.getUserById(id);
        List<PermissionResponse> permissions = response.getBody() != null && response.getBody().getPermissions() != null
                ? response.getBody().getPermissions()
                : Collections.emptyList();
        return ResponseEntity.status(response.getStatusCode()).body(permissions);
    }

    public ResponseEntity<UserResponse> activateUser(String id) {
        return authorizationServerPort.activateUser(id);
    }

    public ResponseEntity<UserResponse> deactivateUser(String id) {
        return authorizationServerPort.deactivateUser(id);
    }

    public ResponseEntity<UserResponse> assignRolesToUser(String id, AssignRolesRequest request) {
        return authorizationServerPort.assignRolesToUser(id, request);
    }

    public ResponseEntity<UserResponse> removeRolesFromUser(String id, AssignRolesRequest request) {
        return authorizationServerPort.removeRolesFromUser(id, request);
    }

    public ResponseEntity<UserResponse> assignPermissionsToUser(String id, AssignPermissionsRequest request) {
        return authorizationServerPort.assignPermissionsToUser(id, request);
    }

    public ResponseEntity<UserResponse> removePermissionsFromUser(String id, AssignPermissionsRequest request) {
        return authorizationServerPort.removePermissionsFromUser(id, request);
    }

    public ResponseEntity<PaginatedRolesResponse> listRoles() {
        return authorizationServerPort.listRoles();
    }

    public ResponseEntity<RoleResponse> createRole(CreateRoleRequest request) {
        return authorizationServerPort.createRole(request);
    }

    public ResponseEntity<RoleResponse> getRoleById(String id) {
        return authorizationServerPort.getRoleById(id);
    }

    public ResponseEntity<RoleResponse> updateRole(String id, UpdateRoleRequest request) {
        return authorizationServerPort.updateRole(id, request);
    }

    public ResponseEntity<Void> deleteRole(String id) {
        return authorizationServerPort.deleteRole(id);
    }

    public ResponseEntity<PaginatedPermissionsResponse> listRolePermissions(String id) {
        return authorizationServerPort.listRolePermissions(id);
    }

    public ResponseEntity<RoleResponse> assignPermissionToRole(String id, AssignPermissionsRequest request) {
        return authorizationServerPort.assignPermissionToRole(id, request);
    }

    public ResponseEntity<RoleResponse> removePermissionFromRole(String id, AssignPermissionsRequest request) {
        return authorizationServerPort.removePermissionFromRole(id, request);
    }

    public ResponseEntity<PaginatedPermissionsResponse> listPermissions() {
        return authorizationServerPort.listPermissions();
    }

    public ResponseEntity<PermissionResponse> createPermission(CreatePermissionRequest request) {
        return authorizationServerPort.createPermission(request);
    }

    public ResponseEntity<PermissionResponse> getPermissionById(String id) {
        return authorizationServerPort.getPermissionById(id);
    }

    public ResponseEntity<PermissionResponse> updatePermission(String id, UpdatePermissionRequest request) {
        return authorizationServerPort.updatePermission(id, request);
    }

    public ResponseEntity<Void> deletePermission(String id) {
        return authorizationServerPort.deletePermission(id);
    }
}