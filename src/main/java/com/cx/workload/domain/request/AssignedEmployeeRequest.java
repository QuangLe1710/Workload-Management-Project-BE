package com.cx.workload.domain.request;

import com.cx.workload.utils.enumm.EmployeeStatus;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class AssignedEmployeeRequest {

    private Long employeeProjectId;
    private Long employeeId;

    private String projectRole;

    private List<String> workingScope = new ArrayList<>();

    private EmployeeStatus employeeStatus;

    // Convenience getter for MyBatis to read joined working scope as a single String
    public String getWorkingScopeStr() {
        if (workingScope == null || workingScope.isEmpty()) return null;
        return String.join(",", workingScope);
    }

    // Convenience getter to expose status as String
    public String getEmployeeStatusStr() {
        return employeeStatus == null ? null : employeeStatus.name();
    }

}
