package com.cx.workload.entity;

import lombok.*;
import org.apache.ibatis.type.Alias;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Alias("EmployeeProject")
public class EmployeeProject extends Audit {

    private Long id;

    private Long employeeId;

    private Long projectId;

    private String projectRole;

    private String workingScope;

    private String status;

    private Employee employee;

    private Project project;

}
