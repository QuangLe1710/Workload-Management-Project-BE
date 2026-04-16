package com.cx.workload.service.impl;

import com.cx.workload.config.exception.InvalidException;
import com.cx.workload.config.security.service.UserDetailsImpl;
import com.cx.workload.domain.response.AuthUserResponse;
import com.cx.workload.domain.response.AuthenticationResponse;
import com.cx.workload.entity.User;
import com.cx.workload.mapper.RefreshTokenMapper;
import com.cx.workload.mapper.UserMapper;
import com.cx.workload.service.AuthenticationService;
import com.cx.workload.utils.JwtUtils;
import com.cx.workload.utils.constants.MessageConstants;
import com.nimbusds.jwt.JWTClaimsSet;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthenticationServiceImpl implements AuthenticationService {

    private final JwtUtils jwtUtils;
    private final AuthenticationManager authenticationManager;
    private final RefreshTokenMapper refreshTokenMapper;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;

    @Override
    public AuthenticationResponse login(String username, String password, HttpServletRequest request) {
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(username, password)
            );
            
            UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
            String accessToken = jwtUtils.generateAccessToken(userDetails);
            String refreshToken = jwtUtils.generateRefreshToken(userDetails);
            
            AuthUserResponse userResponse = buildUserResponse(userDetails);

            return new AuthenticationResponse(accessToken, refreshToken, userResponse);
        } catch (BadCredentialsException ex) {
            throw new BadCredentialsException(MessageConstants.AUTHENTICATION.BAD_CREDENTIAL.messageCode());
        }
    }

    @Override
    public AuthenticationResponse refresh(String refreshToken) {
        validateRefreshToken(refreshToken);
        JWTClaimsSet claims = jwtUtils.getClaimsFromToken(refreshToken, false);
        UserDetailsImpl userDetails = jwtUtils.createUserDetails(claims);
        String newAccessToken = jwtUtils.generateAccessToken(userDetails);
        String newRefreshToken = jwtUtils.generateRefreshToken(userDetails);
        revokeRefreshToken(refreshToken);
        AuthUserResponse userResponse = buildUserResponse(userDetails);
        return new AuthenticationResponse(newAccessToken, newRefreshToken, userResponse);
    }

    @Override
    public void logout(String refreshToken) {
        validateRefreshToken(refreshToken);
        revokeRefreshToken(refreshToken);
    }

    private void revokeRefreshToken(String refreshToken) {
        refreshTokenMapper.findByToken(refreshToken).ifPresentOrElse(
                token -> {
                    if (Boolean.FALSE.equals(token.getRevoked())) {
                        token.setRevoked(true);
                        refreshTokenMapper.update(token);
                    }
                },
                () -> {
                    throw new AccessDeniedException(MessageConstants.AUTHENTICATION.INVALID_REFRESH_TOKEN.messageCode());
                }
        );
    }

    private void validateRefreshToken(String refreshToken) {
        if (StringUtils.isBlank(refreshToken) || !jwtUtils.validateToken(refreshToken, false)) {
            throw new AccessDeniedException(MessageConstants.AUTHENTICATION.INVALID_REFRESH_TOKEN.messageCode());
        }
        refreshTokenMapper.findByToken(refreshToken)
                .filter(token -> Boolean.FALSE.equals(token.getRevoked()))
                .orElseThrow(() -> new AccessDeniedException(MessageConstants.AUTHENTICATION.INVALID_REFRESH_TOKEN.messageCode()));
    }

    @Override
    public UserDetails getCurrentUserDetails() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null && authentication.getPrincipal() instanceof UserDetailsImpl) {
            return (UserDetailsImpl) authentication.getPrincipal();
        }
        return null;
    }

    private AuthUserResponse buildUserResponse(UserDetailsImpl userDetails) {
        AuthUserResponse userResponse = new AuthUserResponse();
        userResponse.setUserId(userDetails.getUserId());
        userResponse.setUsername(userDetails.getUsername());
        userResponse.setIsActive(userDetails.isEnabled());
        userResponse.setRoleId(userDetails.getRoleId());
        userResponse.setRoleCode(userDetails.getRoleCode());
        userResponse.setRoleName(userDetails.getRoleName());
        userResponse.setTeamId(userDetails.getTeamId());
        userResponse.setTeamCode(userDetails.getTeamCode());
        userResponse.setTeamName(userDetails.getTeamName());
        
        return userResponse;
    }

    @Override
    public void changePassword(com.cx.workload.domain.request.ResetPasswordRequest request) {
        if (request == null || request.getUserId() == null) {
            throw new BadCredentialsException(MessageConstants.AUTHENTICATION.BAD_CREDENTIAL.messageCode());
        }

        User user = userMapper.findById(request.getUserId())
                .orElseThrow(() -> new BadCredentialsException(MessageConstants.AUTHENTICATION.BAD_CREDENTIAL.messageCode()));

        // Verify old password
        if (!passwordEncoder.matches(request.getOldPassword(), user.getPassword())) {
            throw new InvalidException(MessageConstants.AUTHENTICATION.INVALID_PASSWORD);
        }

        String encoded = passwordEncoder.encode(request.getNewPassword());
        user.setPassword(encoded);
        user.preUpdate();
        userMapper.updatePassword(user);
    }

}