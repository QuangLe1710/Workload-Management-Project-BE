package com.cx.workload.controller.v1;

import com.cx.workload.domain.request.GetAllUsersRequest;
import com.cx.workload.domain.request.UserCreateRequest;
import com.cx.workload.domain.request.UserResetPasswordRequest;
import com.cx.workload.domain.request.UserUpdateRequest;
import jakarta.validation.Valid;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/api/v1/users")
public interface UserController {

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    ResponseEntity<?> createUser(@Valid @RequestBody UserCreateRequest request);

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    ResponseEntity<?> getUserById(@PathVariable Long id);

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    ResponseEntity<?> getAllUsers(@ParameterObject GetAllUsersRequest request);

    @GetMapping("/non-leaders")
    @PreAuthorize("hasRole('ADMIN')")
    ResponseEntity<?> getAllNonLeaderUsers();

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    ResponseEntity<?> updateUser(@PathVariable Long id, @Valid @RequestBody UserUpdateRequest request);

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    ResponseEntity<?> deleteUser(@PathVariable Long id);

    @PatchMapping("/{id}/reset-password")
    @PreAuthorize("hasRole('ADMIN')")
    ResponseEntity<?> resetPassword(@PathVariable Long id, @Valid @RequestBody UserResetPasswordRequest request);

}

