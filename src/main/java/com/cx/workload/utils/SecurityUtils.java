package com.cx.workload.utils;

import com.cx.workload.config.exception.SecurityException;
import com.cx.workload.config.security.service.UserDetailsImpl;
import com.cx.workload.utils.constants.MessageConstants;
import com.cx.workload.utils.enumm.RoleType;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

public class SecurityUtils {

    private SecurityUtils() {
    }

    public static UserDetailsImpl getCurrentUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated()
                || !(auth.getPrincipal() instanceof UserDetailsImpl)) {
            throw new SecurityException(MessageConstants.SECURITY.NO_AUTHENTICATED_USER);
        }
        return (UserDetailsImpl) auth.getPrincipal();
    }

    public static Long getCurrentUserId() {
        return getCurrentUser().getUserId();
    }

    public static Long getCurrentTeamId() {
        UserDetailsImpl user = getCurrentUser();
        if (user.getTeamId() == null) {
            throw new SecurityException(MessageConstants.SECURITY.NO_TEAM);
        }
        return user.getTeamId();
    }

    public static String getCurrentTeamCode() {
        return getCurrentUser().getTeamCode();
    }

    public static String getCurrentTeamName() {
        return getCurrentUser().getTeamName();
    }

    public static String getCurrentRoleCode() {
        return getCurrentUser().getRoleCode();
    }

    public static boolean isAdmin() {
        return RoleType.ADMIN.getCode().equals(getCurrentRoleCode());
    }

    public static boolean isTeamLeader() {
        return RoleType.TEAM_LEADER.getCode().equals(getCurrentRoleCode());
    }

    public static boolean isReporter() {
        return RoleType.REPORTER.getCode().equals(getCurrentRoleCode());
    }

    public static boolean canAccessTeam(Long teamId) {
        if (isAdmin()) return true;

        Long currentTeamId = getCurrentUser().getTeamId();
        if (currentTeamId == null) {
            throw new SecurityException(MessageConstants.SECURITY.NO_TEAM);
        }
        if (!currentTeamId.equals(teamId)) {
            throw new SecurityException(MessageConstants.SECURITY.ACCESS_DENIED_TEAM);
        }
        return true;
    }
}