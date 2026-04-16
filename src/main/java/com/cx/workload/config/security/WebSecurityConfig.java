package com.cx.workload.config.security;

import com.cx.workload.filter.JwtAuthenticationFilter;
import com.cx.workload.filter.NotFoundExceptionFilter;
import com.cx.workload.utils.enumm.RoleType;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfigurationSource;

import static org.springframework.security.config.http.SessionCreationPolicy.STATELESS;

/**
 * Configuration class for Spring Security.
 * Sets up security filters, authentication providers, and exception handling.
 */
@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
@EnableMethodSecurity
public class WebSecurityConfig {

    // List of URLs that are publicly accessible without authentication
    private static final String[] WHITE_LIST_URL = {
            "/api/v0/auth/**",
            "/swagger-ui/**",
            "/swagger-ui.html",
            "/v3/api-docs/**",
            "/swagger-resources/**",
            "/webjars/**"
    };

    private final JwtAuthenticationFilter jwtAuthFilter;
    private final NotFoundExceptionFilter notFoundExceptionFilter;
    private final AuthenticationProvider authenticationProvider;
    private final CustomSecurityExceptionHandler customAccessDeniedHandler;
    private final CorsConfigurationSource corsConfigurationSource;

    /**
     * Configures the security filter chain for the application.
     *
     * @param http the HttpSecurity object to configure
     * @return the configured SecurityFilterChain
     * @throws Exception if an error occurs during configuration
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http
                .cors(i -> i.configurationSource(corsConfigurationSource))
                .csrf(AbstractHttpConfigurer::disable)
                .sessionManagement(s -> s.sessionCreationPolicy(STATELESS))
                .authorizeHttpRequests(auth -> auth
                        // ── Public ────────────────────────────────────────────
                        .requestMatchers(WHITE_LIST_URL).permitAll()

                        // ── Master settings: Admin only ───────────────────────
                        .requestMatchers("/api/v0/master-settings/**")
                        .hasRole(RoleType.ADMIN.getCode())

                        // ── Teams: Admin only ─────────────────────────────────
                        .requestMatchers("/api/v0/teams/**")
                        .hasRole(RoleType.ADMIN.getCode())

                        // ── Users: Admin only ─────────────────────────────────
                        .requestMatchers("/api/v1/users/**")
                        .hasRole(RoleType.ADMIN.getCode())

                        // ── Positions: Admin + TeamLeader only ─────────────────────────────
                        .requestMatchers("/api/v1/positions/**")
                        .hasAnyRole(RoleType.ADMIN.getCode(), RoleType.TEAM_LEADER.getCode())

                        // ── Employees: Admin + Team Leader ────────────────────
                        // ── GetEmployees: Admin + Team Leader + User ────────────────────
                        .requestMatchers("api/v1/employees","/api/v1/employees/**")
                        .hasAnyRole(RoleType.ADMIN.getCode(), RoleType.TEAM_LEADER.getCode(), RoleType.USER.getCode(), RoleType.REPORTER.getCode())

                        // ── Projects ──────────────────────────────────────────
                        .requestMatchers(HttpMethod.GET, "/api/v0/projects/**")
                        .hasAnyRole(RoleType.allCodes())
                        .requestMatchers(HttpMethod.POST, "/api/v0/projects/**")
                        .hasAnyRole(RoleType.ADMIN.getCode(), RoleType.TEAM_LEADER.getCode())
                        .requestMatchers(HttpMethod.PUT, "/api/v0/projects/**")
                        .hasAnyRole(RoleType.ADMIN.getCode(), RoleType.TEAM_LEADER.getCode())
                        .requestMatchers(HttpMethod.DELETE, "/api/v0/projects/**")
                        .hasRole(RoleType.ADMIN.getCode())

                        // ── Tasks ─────────────────────────────────────────────
                        .requestMatchers(HttpMethod.POST, "/api/v0/tasks/**")
                        .hasAnyRole(RoleType.ADMIN.getCode(), RoleType.TEAM_LEADER.getCode())
                        .requestMatchers(HttpMethod.PUT, "/api/v0/tasks/**")
                        .hasAnyRole(RoleType.ADMIN.getCode(), RoleType.TEAM_LEADER.getCode())
                        .requestMatchers(HttpMethod.DELETE, "/api/v0/tasks/**")
                        .hasRole(RoleType.ADMIN.getCode())

                        // ── Workload import: Admin + Team Leader ──────────────
                        .requestMatchers("/api/v1/workload-import/**")
                        .hasAnyRole(RoleType.ADMIN.getCode(), RoleType.TEAM_LEADER.getCode())

                        // ── Workload report: Admin, TL, Reporter ──────────────
                        .requestMatchers("/api/v1/workload-report/**")
                        .hasAnyRole(RoleType.ADMIN.getCode(), RoleType.TEAM_LEADER.getCode(), RoleType.REPORTER.getCode())

                        // ── Dashboard: tất cả đã login ────────────────────────
                        .requestMatchers("/api/v1/dashboard/**")
                        .hasAnyRole(RoleType.allCodes())

                        .anyRequest().authenticated()
                )
                .addFilterBefore(notFoundExceptionFilter, UsernamePasswordAuthenticationFilter.class)
                .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class)
                .authenticationProvider(authenticationProvider)
                .exceptionHandling(ex -> ex
                        .accessDeniedHandler(customAccessDeniedHandler)
                        .authenticationEntryPoint(customAccessDeniedHandler))
                .build();
    }

}