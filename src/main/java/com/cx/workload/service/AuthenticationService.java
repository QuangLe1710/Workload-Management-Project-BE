package com.cx.workload.service;

import com.cx.workload.domain.response.AuthenticationResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.core.userdetails.UserDetails;

public interface AuthenticationService {

    AuthenticationResponse login(String username, String password, HttpServletRequest request);

    AuthenticationResponse refresh(String refreshToken);

    void logout(String refreshToken);

    UserDetails getCurrentUserDetails();

    void changePassword(com.cx.workload.domain.request.ResetPasswordRequest request);

}
