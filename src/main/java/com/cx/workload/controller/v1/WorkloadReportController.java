package com.cx.workload.controller.v1;

import com.cx.workload.controller.base.APIResponse;
import com.cx.workload.domain.request.WorkloadReportRequest;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.io.IOException;

@RequestMapping("/api/v1/workload-report")
public interface WorkloadReportController {

    @GetMapping("")
    ResponseEntity<APIResponse<?>> getWorkloadReport(
            @ParameterObject WorkloadReportRequest request
    );

    @GetMapping("/export")
    ResponseEntity<byte[]> exportWorkloadReport(
            @ParameterObject WorkloadReportRequest request
    ) throws IOException;

}
