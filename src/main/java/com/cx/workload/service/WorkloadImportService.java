package com.cx.workload.service;

import com.cx.workload.domain.dto.WorkloadImportItemDTO;
import com.cx.workload.entity.Task;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface WorkloadImportService {

    List<WorkloadImportItemDTO> importWorkloadExcel(MultipartFile file);
    void insertTasksWithCutoffDate(List<Task> tasksToInsert);

}
