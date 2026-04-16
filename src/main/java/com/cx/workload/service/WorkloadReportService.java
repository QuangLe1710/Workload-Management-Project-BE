package com.cx.workload.service;

import com.cx.workload.domain.request.WorkloadReportRequest;
import com.cx.workload.domain.response.WorkloadReportResponse;

import java.io.IOException;
import java.util.List;

public interface WorkloadReportService {

    List<WorkloadReportResponse> getWorkloadReport(WorkloadReportRequest request);

    byte[] exportWorkloadReport(WorkloadReportRequest request) throws IOException;

}
