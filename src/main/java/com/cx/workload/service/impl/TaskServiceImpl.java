package com.cx.workload.service.impl;

import com.cx.workload.controller.base.PageResponse;
import com.cx.workload.domain.dto.TaskDto;
import com.cx.workload.domain.request.GetAllTaskRequest;
import com.cx.workload.mapper.TaskMapper;
import com.cx.workload.service.TaskService;
import com.cx.workload.utils.PaginationUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TaskServiceImpl implements TaskService {
    private final TaskMapper taskMapper;

    @Override
    public PageResponse<TaskDto> getAllTasks(GetAllTaskRequest request) {
        var totalElements = taskMapper.count(request);

        return new PageResponse<>(
                taskMapper.findAll(request),
                totalElements,
                PaginationUtils.calculateTotalPages(totalElements, request.getSize())
        );
    }
}
