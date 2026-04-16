package com.cx.workload.config.security.service;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.cx.workload.entity.User;
import lombok.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Implementation of the UserDetails interface for Spring Security.
 * Represents the authenticated user's details.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserDetailsImpl implements UserDetails {

    private Long userId;
    private String username;

    // Password of the user (ignored in JSON serialization)
    @JsonIgnore
    private String password;
    private Boolean isActive = true;

    // Role info
    private Long roleId;
    private String roleCode;
    private String roleName;

    // Team info
    private Long teamId;
    private String teamCode;
    private String teamName;

    private Collection<? extends GrantedAuthority> authorities;

    /**
     * Constructor for creating a UserDetailsImpl instance with roles.
     *
     * @param username the username of the user
     * @param roles    the list of granted authorities
     */
    public UserDetailsImpl(String username, List<SimpleGrantedAuthority> roles) {
        this.username = username;
        this.authorities = roles;
    }

    /**
     * Builds a UserDetailsImpl instance from a User entity.
     *
     * @param user the User entity
     * @return a UserDetailsImpl instance
     */
    public static UserDetailsImpl build(User user) {
        List<GrantedAuthority> authorities = Collections.emptyList();

        if (user.getRole() != null && user.getRole().getCode() != null) {
            authorities = Collections.singletonList(
                    new SimpleGrantedAuthority("ROLE_" + user.getRole().getCode())
            );
        }

        UserDetailsImpl userDetails = new UserDetailsImpl();
        userDetails.setUserId(user.getId());
        userDetails.setUsername(user.getUsername());
        userDetails.setPassword(user.getPassword());
        userDetails.setIsActive(user.getIsActive());
        userDetails.setAuthorities(authorities);

        // Role
        if (user.getRole() != null) {
            userDetails.setRoleId(user.getRole().getId());
            userDetails.setRoleCode(user.getRole().getCode());
            userDetails.setRoleName(user.getRole().getName());
        }

        // Team
        if (user.getTeam() != null) {
            userDetails.setTeamId(user.getTeam().getId());
            userDetails.setTeamCode(user.getTeam().getCode());
            userDetails.setTeamName(user.getTeam().getName());
        }

        return userDetails;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return authorities;
    }

    @Override
    public String getPassword() {
        return password;
    }

    @Override
    public String getUsername() {
        return username;
    }

    @Override
    public boolean isEnabled() {
        return Boolean.TRUE.equals(isActive);
    }

    @Override
    public boolean equals(Object o) {
        return this == o || (o instanceof UserDetailsImpl && Objects.equals(userId, ((UserDetailsImpl) o).userId));
    }

}