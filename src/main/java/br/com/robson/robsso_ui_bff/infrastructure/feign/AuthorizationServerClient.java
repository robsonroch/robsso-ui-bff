package br.com.robson.robsso_ui_bff.infrastructure.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "authorizationServerClient", url = "${auth.server.base-url}")
public interface AuthorizationServerClient {

    @PostMapping("/auth/login")
    ResponseEntity<Object> login(@RequestBody Object body);

    @GetMapping("/admin/users")
    ResponseEntity<Object> listUsers();

    @GetMapping("/admin/roles")
    ResponseEntity<Object> listRoles();

    @GetMapping("/admin/permissions")
    ResponseEntity<Object> listPermissions();

    @GetMapping("/admin/roles/{id}/permissions")
    ResponseEntity<Object> listRolePermissions(@PathVariable("id") String id);

    @GetMapping("/admin/users/{id}/roles")
    ResponseEntity<Object> listUserRoles(@PathVariable("id") String id);

    @GetMapping("/.well-known/jwks.json")
    ResponseEntity<String> getJwks();
}
