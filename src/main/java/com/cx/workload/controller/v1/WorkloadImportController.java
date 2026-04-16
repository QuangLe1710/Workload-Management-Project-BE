package com.cx.workload.controller.v1;

import com.cx.workload.controller.base.APIResponse;
import com.cx.workload.domain.request.WorkloadReportRequest;
import io.swagger.v3.oas.annotations.Parameter;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

@RequestMapping("/api/v1/workload-import")
public interface WorkloadImportController {

    @PostMapping(value = "", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    ResponseEntity<APIResponse<?>> importWorkload(
            @Parameter(
                    description = "The Excel file contains the list of tasks (.xlsx).",
                    required = true
            )
            @RequestParam("file") MultipartFile file
    );

}
