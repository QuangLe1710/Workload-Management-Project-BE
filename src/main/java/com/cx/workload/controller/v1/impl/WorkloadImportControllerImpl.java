package com.cx.workload.controller.v1.impl;

import com.cx.workload.controller.base.APIResponse;
import com.cx.workload.controller.base.MessageUtils;
import com.cx.workload.controller.base.ResponseHeader;
import com.cx.workload.controller.base.ResponseUtils;
import com.cx.workload.controller.v1.WorkloadImportController;
import com.cx.workload.domain.dto.WorkloadImportItemDTO;
import com.cx.workload.service.WorkloadImportService;
import com.cx.workload.service.WorkloadReportService;
import com.cx.workload.utils.constants.MessageConstants;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class WorkloadImportControllerImpl implements WorkloadImportController {

    private final WorkloadImportService workloadImportService;
    private final ResponseHeader headers;

    @Override
    public ResponseEntity<APIResponse<?>> importWorkload(MultipartFile file) {
        List<WorkloadImportItemDTO> result = workloadImportService.importWorkloadExcel(file);
        int count = result.size();
        String message = MessageUtils.getMessage(
                MessageConstants.WORKLOADIMPORT.SUCCESS_IMPORT_EXCEL_FILE,
                new Object[]{count}
        );
        return ResponseUtils.ok(headers.getHeader(), message, workloadImportService.importWorkloadExcel(file));
    }

}
