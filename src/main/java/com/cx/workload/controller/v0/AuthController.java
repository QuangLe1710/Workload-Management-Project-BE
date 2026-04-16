package com.cx.workload.controller.v0;

import com.cx.workload.domain.request.LoginRequest;
import com.cx.workload.domain.request.RefreshTokenRequest;
import com.cx.workload.domain.request.ResetPasswordRequest;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import java.text.ParseException;

@RequestMapping("/api/v0/auth")
public interface AuthController {

    @PostMapping("/login")
    ResponseEntity<?> login(
            @Valid @RequestBody LoginRequest loginRequest,
            HttpServletRequest request
    );

    @PostMapping("/refresh")
    ResponseEntity<?> refresh(
            @Valid @RequestBody RefreshTokenRequest refreshTokenRequest
    );

    @PostMapping("/logout")
    ResponseEntity<?> logout(
            @Valid @RequestBody RefreshTokenRequest refreshTokenRequest
    );
}
