package com.cx.workload.controller.v1;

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

@RequestMapping("/api/v1/auth")
public interface AuthControllerV1 {
    @PostMapping("/change-password")
    ResponseEntity<?> changePassword(
            @Valid @RequestBody ResetPasswordRequest resetPasswordRequest,
            HttpServletRequest request
    ) throws ParseException;
}
