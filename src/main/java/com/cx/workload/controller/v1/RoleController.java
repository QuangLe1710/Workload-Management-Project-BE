package com.cx.workload.controller.v1;

import com.cx.workload.domain.request.RoleCreateRequest;
import com.cx.workload.domain.request.RoleUpdateRequest;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/api/v1/roles")
public interface RoleController {

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    ResponseEntity<?> getAllRoles();

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    ResponseEntity<?> getRoleById(@PathVariable Long id);

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    ResponseEntity<?> createRole(@Valid @RequestBody RoleCreateRequest request);

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    ResponseEntity<?> updateRole(@PathVariable Long id, @Valid @RequestBody RoleUpdateRequest request);

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    ResponseEntity<?> deleteRole(@PathVariable Long id);

}
