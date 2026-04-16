package com.cx.workload.entity;

import lombok.Getter;
import lombok.Setter;
import org.apache.ibatis.type.Alias;

@Getter
@Setter
@Alias("User")
public class User extends Audit {

    private Long id;

    private String username;

    private String fullName;

    private String password;

    private Boolean isActive = true;

    private Long roleId;

    private Role role;

    private Long teamId;

    private Team team;

}
