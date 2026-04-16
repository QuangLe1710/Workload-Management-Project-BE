package com.cx.workload.service;

import com.cx.workload.controller.base.PageResponse;
import com.cx.workload.domain.dto.TaskDto;
import com.cx.workload.domain.request.GetAllTaskRequest;

public interface TaskService {
    PageResponse<TaskDto> getAllTasks(GetAllTaskRequest request);
}
