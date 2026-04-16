package com.cx.workload.domain.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

@Getter
@Setter
@Accessors(chain = true)
@AllArgsConstructor
@NoArgsConstructor
public class UserResponse {

    private Long id;

    private String username;

    private String fullName;

    private Boolean isActive;

    private Long roleId;

    private String roleCode;

    private String roleName;

    private Long teamId;

    private String teamCode;

    private String teamName;

    /** True nếu user này đang là leader của một team */
    private Boolean isTeamLeader;

    /** Tên team mà user đang làm leader (nếu có) */
    private String leadingTeamName;

}
