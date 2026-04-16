package com.cx.workload.service;

import com.cx.workload.controller.base.PageResponse;
import com.cx.workload.domain.request.EmployeeCreateRequest;
import com.cx.workload.domain.request.EmployeeDetailRequest;
import com.cx.workload.domain.request.EmployeeUpdateRequest;
import com.cx.workload.domain.request.GetAllEmployeeRequest;
import com.cx.workload.domain.response.EmployeeResponse;
import com.cx.workload.domain.response.EmployeeDetailResponse;
import org.springframework.web.multipart.MultipartFile;

public interface EmployeeService {

    PageResponse<EmployeeResponse> getEmployees(GetAllEmployeeRequest getAllEmployeeRequest);

    EmployeeResponse getDetail(Long employeeId);

    EmployeeDetailResponse getDetailWorkload(Long id, EmployeeDetailRequest employeeDetailRequest);

    void createEmployee(EmployeeCreateRequest employeeCreateRequest);

    void updateEmployee(Long Id, EmployeeUpdateRequest employeeUpdateRequest);

    void deleteEmployee(Long Id);

    String importEmployees(MultipartFile file, Long teamId);
}
