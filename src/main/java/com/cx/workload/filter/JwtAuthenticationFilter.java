package com.cx.workload.filter;

import com.nimbusds.jwt.JWTClaimsSet;
import com.cx.workload.config.security.service.UserDetailsImpl;
import com.cx.workload.service.impl.UserDetailsServiceImpl;
import com.cx.workload.utils.JwtUtils;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.lang.NonNull;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.security.web.util.matcher.RequestMatcher;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private static final String CLAIM_USERNAME = "username";

    private static final RequestMatcher SKIP_API_V0 = request -> request.getServletPath().startsWith("/api/v0/auth/");

    private final JwtUtils jwtTokenUtil;
    private final UserDetailsServiceImpl userDetailsService;

    @Override
    protected void doFilterInternal(@NonNull HttpServletRequest request,
                                    @NonNull HttpServletResponse response,
                                    @NonNull FilterChain filterChain)
            throws ServletException, IOException {

        if (SKIP_API_V0.matches(request)) {
            filterChain.doFilter(request, response);
            return;
        }

        String token = jwtTokenUtil.extractTokenFromRequest(request);

        if (StringUtils.isNotBlank(token) && jwtTokenUtil.validateToken(token, true)) {
            try {
                JWTClaimsSet claims = jwtTokenUtil.getClaimsFromToken(token, true);

                if (claims != null) {
                    String username = claims.getStringClaim(CLAIM_USERNAME);

                    UserDetails userDetails = userDetailsService.loadUserByUsername(username);

                    setAuthentication(userDetails, request);
                }
            } catch (Exception e) {
                // Token hợp lệ nhưng user không tồn tại trong DB (bị xóa/vô hiệu hóa)
                // Không set authentication → request sẽ bị từ chối bởi Spring Security
                logger.warn("Cannot authenticate user from token: " + e.getMessage());
            }
        }

        filterChain.doFilter(request, response);
    }

    private void setAuthentication(UserDetails userDetails,
                                   HttpServletRequest request) {
        UsernamePasswordAuthenticationToken authentication =
                new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
        authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
        SecurityContextHolder.getContext().setAuthentication(authentication);
    }

}