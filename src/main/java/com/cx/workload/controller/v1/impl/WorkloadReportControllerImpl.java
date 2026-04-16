package com.cx.workload.controller.v1.impl;

import com.cx.workload.controller.base.APIResponse;
import com.cx.workload.controller.base.MessageUtils;
import com.cx.workload.controller.base.ResponseHeader;
import com.cx.workload.controller.base.ResponseUtils;
import com.cx.workload.controller.v1.WorkloadReportController;
import com.cx.workload.domain.request.WorkloadReportRequest;
import com.cx.workload.domain.response.WorkloadReportResponse;
import com.cx.workload.service.WorkloadReportService;
import com.cx.workload.utils.constants.MessageConstants;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@RestController
@RequiredArgsConstructor
public class WorkloadReportControllerImpl implements WorkloadReportController {

    private final WorkloadReportService workloadReportService;
    private final ResponseHeader headers;

    @Override
    public ResponseEntity<APIResponse<?>> getWorkloadReport(WorkloadReportRequest request) {
        List<WorkloadReportResponse> report = workloadReportService.getWorkloadReport(request);
        String message = MessageUtils.getMessage(MessageConstants.WORKLOAD_REPORT.SUCCESS_GENERATE);
        return ResponseUtils.ok(headers.getHeader(), message, report);
    }

    @Override
    public ResponseEntity<byte[]> exportWorkloadReport(WorkloadReportRequest request) throws IOException {
        byte[] excelBytes = workloadReportService.exportWorkloadReport(request);

        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyyMMdd");
        String today = LocalDateTime.now().format(fmt);

        String filename;
        if (request.getStartDate() != null && request.getEndDate() != null) {
            // Có cả 2: startDate-endDate
            filename = "Workload_Report_" + request.getStartDate().format(fmt)
                    + "-" + request.getEndDate().format(fmt) + ".xlsx";
        } else if (request.getStartDate() != null) {
            // Chỉ có start: startDate-ngàyXuất
            filename = "Workload_Report_" + request.getStartDate().format(fmt)
                    + "-" + today + ".xlsx";
        } else if (request.getEndDate() != null) {
            // Chỉ có end: đến endDate (không có start = lấy tất cả đến ngày đó)
            filename = "Workload_Report_" + request.getEndDate().format(fmt) + ".xlsx";
        } else {
            // Không có gì: lấy tất cả → dùng ngày xuất
            filename = "Workload_Report_" + today + ".xlsx";
        }

        HttpHeaders responseHeaders = new HttpHeaders();
        responseHeaders.setContentType(MediaType.parseMediaType(
                "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"));
        responseHeaders.setContentDispositionFormData("attachment", filename);
        responseHeaders.setContentLength(excelBytes.length);

        return ResponseEntity.ok()
                .headers(responseHeaders)
                .body(excelBytes);
    }

}
