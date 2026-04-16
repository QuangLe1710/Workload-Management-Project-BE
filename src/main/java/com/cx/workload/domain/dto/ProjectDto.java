package com.cx.workload.domain.dto;

import com.cx.workload.entity.EmployeeProject;
import lombok.Data;

import java.util.List;

@Data
public class ProjectDto {

    private Long id;

    private String code;

    private String name;

    private String token;

    private String teamName;

    private String teamId;

    private String key;

    private List<EmployeeProjectDto> employee;

}
