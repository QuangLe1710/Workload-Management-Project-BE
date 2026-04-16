package com.cx.workload.controller.v1.impl;

import com.cx.workload.controller.base.MessageUtils;
import com.cx.workload.controller.base.PageResponse;
import com.cx.workload.controller.base.ResponseHeader;
import com.cx.workload.controller.base.ResponseUtils;
import com.cx.workload.controller.v1.EmployeeController;
import com.cx.workload.domain.request.EmployeeCreateRequest;
import com.cx.workload.domain.request.EmployeeDetailRequest;
import com.cx.workload.domain.request.EmployeeUpdateRequest;
import com.cx.workload.domain.request.GetAllEmployeeRequest;
import com.cx.workload.domain.response.EmployeeResponse;
import com.cx.workload.domain.response.EmployeeDetailResponse;
import com.cx.workload.service.EmployeeService;
import com.cx.workload.utils.SecurityUtils;
import com.cx.workload.utils.constants.MessageConstants;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequiredArgsConstructor
public class EmployeeControllerImpl implements EmployeeController {

    private final EmployeeService employeeService;
    private final ResponseHeader headers;

    @Override
    public ResponseEntity<PageResponse<EmployeeResponse>> getAllEmployees(GetAllEmployeeRequest getAllEmployeeRequest) {
        return ResponseUtils.ok(headers.getHeader(), employeeService.getEmployees(getAllEmployeeRequest));
    }

    @Override
    public ResponseEntity<?> getEmployee(Long id) {
        EmployeeResponse employee = employeeService.getDetail(id);
        String message = MessageUtils.getMessage(
                MessageConstants.EMPLOYEE.SUCCESS_GET_EMPLOYEE,
                new Object[]{id}
        );
        return ResponseUtils.ok(headers.getHeader(), message, employee);
    }

    @Override
    public ResponseEntity<?> getEmployeeWorkload(Long id, EmployeeDetailRequest employeeDetailRequest) {
        EmployeeDetailResponse employeeResponseDetail = employeeService.getDetailWorkload(id, employeeDetailRequest);
        String message = MessageUtils.getMessage(
                MessageConstants.EMPLOYEE.SUCCESS_GET_EMPLOYEE,
                new Object[]{id}
        );
        return ResponseUtils.ok(headers.getHeader(), message, employeeResponseDetail);
    }


    @Override
    public ResponseEntity<?> createEmployee(EmployeeCreateRequest employeeCreateRequest) {
        employeeService.createEmployee(employeeCreateRequest);
        String message = MessageUtils.getMessage(
                MessageConstants.EMPLOYEE.SUCCESS_CREATE_EMPLOYEE
        );
        return ResponseUtils.ok(headers.getHeader(), message);
    }

    @Override
    public ResponseEntity<?> updateEmployee(Long id, EmployeeUpdateRequest employeeUpdateRequest) {
        employeeService.updateEmployee(id, employeeUpdateRequest);
        String message = MessageUtils.getMessage(
                MessageConstants.EMPLOYEE.SUCCESS_UPDATE_EMPLOYEE,
                new Object[]{id}
        );
        return ResponseUtils.ok(headers.getHeader(), message) ;
    }

    @Override
    public ResponseEntity<?> deleteEmployee(Long id) {
        employeeService.deleteEmployee(id);
        String message = MessageUtils.getMessage(
                MessageConstants.EMPLOYEE.SUCCESS_DELETE_EMPLOYEE,
                new Object[]{id}
        );
        return ResponseUtils.ok(headers.getHeader(), message);
    }

    @Override
    public ResponseEntity<?> importEmployees(MultipartFile file) {
        var message = employeeService.importEmployees(file, SecurityUtils.getCurrentTeamId());
        return ResponseUtils.ok(headers.getHeader(), message);
    }
}
