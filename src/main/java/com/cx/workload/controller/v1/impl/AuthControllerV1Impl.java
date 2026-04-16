package com.cx.workload.controller.v1.impl;

import com.cx.workload.controller.base.MessageUtils;
import com.cx.workload.controller.base.ResponseUtils;
import com.cx.workload.controller.v1.AuthControllerV1;
import com.cx.workload.domain.request.ResetPasswordRequest;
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
public class AuthControllerV1Impl implements AuthControllerV1 {

    private final AuthenticationService authenticationService;
    private final JwtUtils jwtUtils;


    @Override
    public ResponseEntity<?> changePassword(ResetPasswordRequest resetPasswordRequest, HttpServletRequest request) throws ParseException {
        String authHeader = request.getHeader("Authorization");

        String token = null;

        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            token = authHeader.substring(7);
        }

        JWTClaimsSet claims = jwtUtils.getClaimsFromToken(token, true);
        Long userId = claims.getLongClaim("userId");
        resetPasswordRequest.setUserId(userId);
        authenticationService.changePassword(resetPasswordRequest);
        String message = MessageUtils.getMessage(MessageConstants.AUTHENTICATION.SUCCESS_RESET_PASSWORD);
        return ResponseUtils.ok(new HttpHeaders(), message);
    }
}
