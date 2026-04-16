package com.cx.workload.controller.v1;

import com.cx.workload.controller.base.PageResponse;
import com.cx.workload.domain.request.EmployeeCreateRequest;
import com.cx.workload.domain.request.EmployeeDetailRequest;
import com.cx.workload.domain.request.EmployeeUpdateRequest;
import com.cx.workload.domain.request.GetAllEmployeeRequest;
import com.cx.workload.domain.response.EmployeeResponse;
import jakarta.validation.Valid;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RequestMapping("/api/v1/employees")
public interface EmployeeController {

    @GetMapping("")
    ResponseEntity<PageResponse<EmployeeResponse>> getAllEmployees(
            @ParameterObject GetAllEmployeeRequest getAllEmployeeRequest
            );

    @GetMapping("/{id}")
    ResponseEntity<?> getEmployee(
            @PathVariable("id") Long id
    );

    @GetMapping("/{id}/workload")
    ResponseEntity<?> getEmployeeWorkload(
            @PathVariable("id") Long id,
            @ParameterObject EmployeeDetailRequest employeeDetailRequest
    );

    @PostMapping("")
    ResponseEntity<?> createEmployee(
            @Valid @RequestBody EmployeeCreateRequest employeeCreateRequest
    );

    @PutMapping("/{id}")
    ResponseEntity<?> updateEmployee(
            @PathVariable("id") Long id,
            @Valid @RequestBody EmployeeUpdateRequest employeeUpdateRequest
    );

    @DeleteMapping("/{id}")
    ResponseEntity<?> deleteEmployee(
            @PathVariable("id") Long id
    );

    @PreAuthorize("hasRole('TEAM_LEADER')")
    @PostMapping(value = "/import", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    ResponseEntity<?> importEmployees(
            @RequestPart("file") MultipartFile file
    );
}
