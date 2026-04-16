package com.cx.workload.controller.v1.impl;

import com.cx.workload.controller.base.ResponseHeader;
import com.cx.workload.controller.base.ResponseUtils;
import com.cx.workload.controller.v1.DashboardController;
import com.cx.workload.domain.request.GetDashboardRequest;
import com.cx.workload.service.DashboardService;
import com.cx.workload.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class DashboardControllerImpl implements DashboardController {
    private final DashboardService dashboardService;
    private final ResponseHeader headers;

    @Override
    public ResponseEntity<?> getDashboard(GetDashboardRequest request) {
        return ResponseUtils.ok(headers.getHeader(), dashboardService.getDashboard(request));
    }
}
