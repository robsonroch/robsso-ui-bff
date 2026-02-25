package br.com.robson.robsso_ui_bff.adapter.rest;

import br.com.robson.robsso_ui_bff.adapter.mapper.AuthAdminMapper;
import br.com.robson.robsso_ui_bff.adapter.rest.api.AdminApiDelegate;
import br.com.robson.robsso_ui_bff.adapter.rest.dto.*;
import br.com.robson.robsso_ui_bff.application.usecase.AdminUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AdminApiDelegateImpl implements AdminApiDelegate {

    private final AdminUseCase adminUseCase;
    private final AuthAdminMapper mapper;

    @Override
    public ResponseEntity<PaginatedUsersResponse> listUsers(Integer page, Integer size, String q, String sort) {
        var response = adminUseCase.listUsers(page, size, q, sort);
        return mapResponse(response, mapper::toDto);
    }

    @Override
    public ResponseEntity<UserResponse> getUserById(UUID id) {
        var response = adminUseCase.getUserById(id.toString());
        return mapResponse(response, mapper::toDto);
    }

    @Override
    public ResponseEntity<List<RoleResponse>> listUserRoles(UUID id) {
        var response = adminUseCase.listUserRoles(id.toString());
        return mapListResponse(response, mapper::toDto);
    }

    @Override
    public ResponseEntity<List<PermissionResponse>> listUserPermissions(UUID id) {
        var response = adminUseCase.listUserPermissions(id.toString());
        return mapListResponse(response, mapper::toDto);
    }

    @Override
    public ResponseEntity<UserResponse> activateUser(UUID id) {
        var response = adminUseCase.activateUser(id.toString());
        return mapResponse(response, mapper::toDto);
    }

    @Override
    public ResponseEntity<UserResponse> deactivateUser(UUID id) {
        var response = adminUseCase.deactivateUser(id.toString());
        return mapResponse(response, mapper::toDto);
    }

    @Override
    public ResponseEntity<UserResponse> assignRolesToUser(UUID id, AssignRolesRequest assignRolesRequest) {
        var response = adminUseCase.assignRolesToUser(id.toString(), mapper.toDomain(assignRolesRequest));
        return mapResponse(response, mapper::toDto);
    }

    @Override
    public ResponseEntity<UserResponse> removeRolesFromUser(UUID id, AssignRolesRequest assignRolesRequest) {
        var response = adminUseCase.removeRolesFromUser(id.toString(), mapper.toDomain(assignRolesRequest));
        return mapResponse(response, mapper::toDto);
    }

    @Override
    public ResponseEntity<UserResponse> assignPermissionsToUser(UUID id, AssignPermissionsRequest assignPermissionsRequest) {
        var response = adminUseCase.assignPermissionsToUser(id.toString(), mapper.toDomain(assignPermissionsRequest));
        return mapResponse(response, mapper::toDto);
    }

    @Override
    public ResponseEntity<UserResponse> removePermissionsFromUser(UUID id, AssignPermissionsRequest assignPermissionsRequest) {
        var response = adminUseCase.removePermissionsFromUser(id.toString(), mapper.toDomain(assignPermissionsRequest));
        return mapResponse(response, mapper::toDto);
    }

    @Override
    public ResponseEntity<PaginatedRolesResponse> listRoles() {
        var response = adminUseCase.listRoles();
        return mapResponse(response, mapper::toDto);
    }

    @Override
    public ResponseEntity<RoleResponse> createRole(CreateRoleRequest createRoleRequest) {
        var response = adminUseCase.createRole(mapper.toDomain(createRoleRequest));
        return mapResponse(response, mapper::toDto);
    }

    @Override
    public ResponseEntity<RoleResponse> getRoleById(UUID id) {
        var response = adminUseCase.getRoleById(id.toString());
        return mapResponse(response, mapper::toDto);
    }

    @Override
    public ResponseEntity<RoleResponse> updateRole(UUID id, UpdateRoleRequest updateRoleRequest) {
        var response = adminUseCase.updateRole(id.toString(), mapper.toDomain(updateRoleRequest));
        return mapResponse(response, mapper::toDto);
    }

    @Override
    public ResponseEntity<Void> deleteRole(UUID id) {
        return adminUseCase.deleteRole(id.toString());
    }

    @Override
    public ResponseEntity<PaginatedPermissionsResponse> listRolePermissions(UUID id) {
        var response = adminUseCase.listRolePermissions(id.toString());
        return mapResponse(response, mapper::toDto);
    }

    @Override
    public ResponseEntity<RoleResponse> assignPermissionToRole(UUID id, AssignPermissionsRequest assignPermissionsRequest) {
        var response = adminUseCase.assignPermissionToRole(id.toString(), mapper.toDomain(assignPermissionsRequest));
        return mapResponse(response, mapper::toDto);
    }

    @Override
    public ResponseEntity<RoleResponse> removePermissionFromRole(UUID id, AssignPermissionsRequest assignPermissionsRequest) {
        var response = adminUseCase.removePermissionFromRole(id.toString(), mapper.toDomain(assignPermissionsRequest));
        return mapResponse(response, mapper::toDto);
    }

    @Override
    public ResponseEntity<PaginatedPermissionsResponse> listPermissions() {
        var response = adminUseCase.listPermissions();
        return mapResponse(response, mapper::toDto);
    }

    @Override
    public ResponseEntity<PermissionResponse> createPermission(CreatePermissionRequest createPermissionRequest) {
        var response = adminUseCase.createPermission(mapper.toDomain(createPermissionRequest));
        return mapResponse(response, mapper::toDto);
    }

    @Override
    public ResponseEntity<PermissionResponse> getPermissionById(UUID id) {
        var response = adminUseCase.getPermissionById(id.toString());
        return mapResponse(response, mapper::toDto);
    }

    @Override
    public ResponseEntity<PermissionResponse> updatePermission(UUID id, UpdatePermissionRequest updatePermissionRequest) {
        var response = adminUseCase.updatePermission(id.toString(), mapper.toDomain(updatePermissionRequest));
        return mapResponse(response, mapper::toDto);
    }

    @Override
    public ResponseEntity<Void> deletePermission(UUID id) {
        return adminUseCase.deletePermission(id.toString());
    }

    private <S, T> ResponseEntity<T> mapResponse(ResponseEntity<S> source, Function<S, T> mapperFunction) {
        HttpHeaders headers = new HttpHeaders();
        headers.putAll(source.getHeaders());
        if (source.getBody() == null) {
            return new ResponseEntity<>(headers, source.getStatusCode());
        }
        return new ResponseEntity<>(mapperFunction.apply(source.getBody()), headers, source.getStatusCode());
    }

    private <S, T> ResponseEntity<List<T>> mapListResponse(ResponseEntity<List<S>> source, Function<S, T> mapperFunction) {
        HttpHeaders headers = new HttpHeaders();
        headers.putAll(source.getHeaders());
        List<T> mapped = source.getBody() == null
                ? List.of()
                : source.getBody().stream().map(mapperFunction).collect(Collectors.toList());
        return new ResponseEntity<>(mapped, headers, source.getStatusCode());
    }
}