package com.cx.workload.domain.response;

import com.cx.workload.entity.EmployeeProject;
import lombok.Data;

import java.util.List;

@Data
public class GetAllProjectResponse {

    private Long id;

    private String code;

    private String name;

    private String token;

    private String teamName;

    private String key;

    private int totalEmployees;

}
