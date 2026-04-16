package com.cx.workload.domain.request;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class AssignEmployeeOfProjectRequest {

    private List<AssignedEmployeeRequest> assignedEmployees = new ArrayList<>();

}
