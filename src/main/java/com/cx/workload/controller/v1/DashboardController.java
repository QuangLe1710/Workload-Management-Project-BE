package com.cx.workload.controller.v1;

import com.cx.workload.domain.request.GetAllTaskRequest;
import com.cx.workload.domain.request.GetDashboardRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/api/v1/dashboards")
public interface DashboardController {
    @GetMapping
    ResponseEntity<?> getDashboard(GetDashboardRequest request);
}


