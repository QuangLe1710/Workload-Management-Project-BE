package com.cx.workload.entity;

import lombok.Getter;
import lombok.Setter;
import org.apache.ibatis.type.Alias;

import java.util.List;

@Getter
@Setter
@Alias("Project")
public class Project extends Audit {

    private Long id;

    private String code;

    private String name;

    private String token;

    private String team;

    private Long teamId;

    private String key;

    private List<EmployeeProject> employee;
}
