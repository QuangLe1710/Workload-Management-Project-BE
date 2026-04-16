package com.cx.workload.domain.response;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

@Getter
@Setter
@Accessors(chain = true)
@NoArgsConstructor
public class AuthUserResponse {

    private Long userId;

    private String username;

    private Boolean isActive;

    private Long roleId;

    private String roleCode;

    private String roleName;

    private Long teamId;

    private String teamCode;

    private String teamName;

}
