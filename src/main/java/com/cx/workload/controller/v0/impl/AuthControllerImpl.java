package com.cx.workload.controller.v0.impl;

import com.cx.workload.controller.base.MessageUtils;
import com.cx.workload.controller.base.ResponseUtils;
import com.cx.workload.controller.v0.AuthController;
import com.cx.workload.domain.request.LoginRequest;
import com.cx.workload.domain.request.RefreshTokenRequest;
import com.cx.workload.domain.request.ResetPasswordRequest;
import com.cx.workload.domain.response.AuthenticationResponse;
import com.cx.workload.service.AuthenticationService;
import com.cx.workload.utils.JwtUtils;
import com.cx.workload.utils.constants.MessageConstants;
import com.nimbusds.jwt.JWTClaimsSet;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.text.ParseException;

@RestController
@RequiredArgsConstructor
public class AuthControllerImpl implements AuthController {

    private final AuthenticationService authenticationService;
    private final JwtUtils jwtUtils;

    @Override
    public ResponseEntity<?> login(LoginRequest loginRequest, HttpServletRequest request) {
        AuthenticationResponse response = authenticationService.login(
                loginRequest.getUsername(),
                loginRequest.getPassword(),
                request
        );
        String message = MessageUtils.getMessage(MessageConstants.AUTHENTICATION.SUCCESS_LOGIN);
        return ResponseUtils.ok(new HttpHeaders(), message, response);
    }

    @Override
    public ResponseEntity<?> refresh(RefreshTokenRequest refreshTokenRequest) {
        AuthenticationResponse response = authenticationService.refresh(
                refreshTokenRequest.getRefreshToken()
        );
        String message = MessageUtils.getMessage(MessageConstants.AUTHENTICATION.SUCCESS_REFRESH);
        return ResponseUtils.ok(new HttpHeaders(), message, response);
    }

    @Override
    public ResponseEntity<?> logout(RefreshTokenRequest refreshTokenRequest) {
        authenticationService.logout(refreshTokenRequest.getRefreshToken());
        String message = MessageUtils.getMessage(MessageConstants.AUTHENTICATION.SUCCESS_LOGOUT);
        return ResponseUtils.ok(new HttpHeaders(), message);
    }
}
