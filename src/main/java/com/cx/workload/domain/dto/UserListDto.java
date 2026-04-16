package com.cx.workload.domain.dto;

import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserListDto {

    private Long id;

    private String username;

    private String email;

    private String employeeId;

    private String fullName;

    private Long roleId;

    private String roleName;

    private String roleCode;

    private List<String> accessScopes;

    private List<String> permissions;

    private Boolean isLock;

    private LocalDateTime lastLogin;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    private String createdBy;

    private String updatedBy;

    private Boolean isTempLocked;

    private Long lockCnt;

    public UserListDto(Long id, String username, String email, String employeeId,
                       String fullName,
                       Long roleId, String roleName, String roleCode,
                       Boolean isLock, LocalDateTime lastLogin,
                       LocalDateTime createdAt, LocalDateTime updatedAt,
                       String createdBy, String updatedBy, Long lockCnt) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.employeeId = employeeId;
        this.fullName = fullName;
        this.roleId = roleId;
        this.roleName = roleName;
        this.roleCode = roleCode;
        this.isLock = isLock;
        this.lastLogin = lastLogin;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.createdBy = createdBy;
        this.updatedBy = updatedBy;
        this.lockCnt = lockCnt;
    }


}
